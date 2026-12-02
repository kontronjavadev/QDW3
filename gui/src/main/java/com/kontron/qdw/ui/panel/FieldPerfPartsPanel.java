package com.kontron.qdw.ui.panel;

import static com.kontron.qdw.ui.TranslationKeys.*;
import static com.kontron.qdw.ui.UserSession.*;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;
import java.util.function.*;

import org.apache.commons.lang3.StringUtils;
import org.primefaces.PrimeFaces;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.kontron.qdw.boundary.material.MaterialBoundaryService;
import com.kontron.qdw.boundary.mv.FieldPerfReportService;
import com.kontron.qdw.dto.material.MaterialListSapDTO;
import com.kontron.qdw.dto.mv.report.*;
import com.kontron.qdw.ui.UserSession;
import com.kontron.qdw.ui.dialog.ViewMaterialDialog;
import com.kontron.qdw.ui.view.util.CopyClipboard;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import net.sourceforge.jbizmo.commons.webclient.primefaces.tree.TreeNavigatorItem;
import net.sourceforge.jbizmo.commons.webclient.primefaces.util.MessageUtil;

@Named("fieldPerfPartsPanel")
@SessionScoped
public class FieldPerfPartsPanel extends CopyClipboard implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String ITEM_LABEL_SEPARATOR = ": ";
    private static final String UNSET_MATERIAL = "—";

    private static final String PARTRESULT_TYPE_NODE = "PARTRESULT_TYPE_NODE";

    private final UserSession userSession;
    private transient ResourceBundle bundle;
    private String currentPageURL;
    private final transient FieldPerfReportService reportService;
    private final transient MaterialBoundaryService materialService;

    private Supplier<FieldPerfReportSearchObject> searchObjSupp;
    private Supplier<FieldPerfReportResultDTO[]> reportHeaderSupp;
    private Supplier<List<FieldPerfReportResultDTO[]>> reportDataSupp;
    private BiFunction<Integer, Integer, Boolean> detailPossible;
    private IntConsumer tabIndexCons;

    private transient DefaultTreeNode<String> rootNode;
    private transient TreeNode<TreeNavigatorItem> selectedNode;
    private int itemCount;



    public FieldPerfPartsPanel() {
        userSession = null;
        reportService = null;
        materialService = null;
    }

    @Inject
    public FieldPerfPartsPanel(UserSession userSession, FieldPerfReportService reportService, MaterialBoundaryService materialService) {
        this.userSession = userSession;
        this.reportService = reportService;
        this.materialService = materialService;
    }



    public void initView(Supplier<FieldPerfReportSearchObject> searchObjSupp,
            Supplier<FieldPerfReportResultDTO[]> reportHeaderSupp,
            Supplier<List<FieldPerfReportResultDTO[]>> reportDataSupp,
            BiFunction<Integer, Integer, Boolean> detailPossible,
            IntConsumer tabIndexCons) {
        logger.debug("Initialize grid panel");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        this.searchObjSupp = searchObjSupp;
        this.reportHeaderSupp = reportHeaderSupp;
        this.reportDataSupp = reportDataSupp;
        this.detailPossible = detailPossible;
        this.tabIndexCons = tabIndexCons;

        logger.debug("Grid panel initialization finished");
    }

    public void reset() {
        rootNode = null;
        selectedNode = null;
    }



    public void showParts(int rowIndex, int colIndex) {
        if (!detailPossible.apply(rowIndex, colIndex)) {
            return;
        }
        logger.info("showParts() zu (x, y): {}, {}", rowIndex, colIndex);

        List<FieldPerfReportPartResultDTO> parts = executeParts(rowIndex, colIndex);
        addPartsToTree(parts);

        // weist den Browser an, sofort auf den Parts-Tab (Index 3) zu wechseln
        PrimeFaces.current().executeScript("PF('tabview2Widget').select(3);");
        tabIndexCons.accept(3);
    }



    private List<FieldPerfReportPartResultDTO> executeParts(int rowIndex, int colIndex) {
        if (!detailPossible.apply(rowIndex, colIndex)) {
            return Collections.emptyList();
        }
        String shipValue = reportHeaderSupp.get()[colIndex].getLabel(); // colHeader, Spaltenüberschriften: supplier arrival (shipped)
        String returnValue = reportDataSupp.get().get(rowIndex)[0].getLabel(); // rowHeader, Zeilenbeschriftungen: repair arrival (returned)

        logger.info("Perform parts execution for (x) supplier arrival (shipped) {} and (y) repair arrival (returned) {}",
                shipValue, returnValue);

        boolean qrelCol = shipValue.equals(bundle.getString(FIELDPERFREPORTVIEW_COL_QREL_PERIOD));
        boolean sumRow = returnValue.equals(bundle.getString(FIELDPERFREPORTVIEW_ROW_SUM));
        LocalDate shipDate = null;
        LocalDate returnDate = null;
        try {
            if (!qrelCol) {
                String[] s = shipValue.split("-");
                shipDate = LocalDate.of(Integer.parseInt(s[0]), Integer.parseInt(s[1]), 1);
            }
            if (!sumRow) {
                String[] s = returnValue.split("-");
                returnDate = LocalDate.of(Integer.parseInt(s[0]), Integer.parseInt(s[1]), 1);
            }
        }
        catch (NumberFormatException | DateTimeException e) {
            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_EXEC_REPORT_FAIL, e);
            return Collections.emptyList();
        }

        logger.debug("returnDate: {}, shipDate: {}", returnDate, shipDate);

        searchObjSupp.get().setShipDate(shipDate);
        searchObjSupp.get().setReturnDate(returnDate);

        // Rückgabewert Map<String, Long>, der dann in eine List<String[]> gewandelt wird.
        // besser vielleicht List<Record<String, Int>>?
        if (qrelCol && sumRow) {
            return reportService.getAllErrorPositions(searchObjSupp.get());
        }
        else {
            return reportService.getErrorPositionReport(searchObjSupp.get());
        }
    }



    private void addPartsToTree(List<FieldPerfReportPartResultDTO> parts) {
        itemCount = parts.size();

        // Create root node
        rootNode = new DefaultTreeNode<>("rootNode", null);
        addNodesRecursive(rootNode, parts, false);
    }

    private void addNodesRecursive(DefaultTreeNode<?> parentNode, List<FieldPerfReportPartResultDTO> partsToAdd, boolean isX2) {
        for (final FieldPerfReportPartResultDTO part : partsToAdd) {
            String matNr = matNrOfPartResult(part);
            String itemText = itemTextOfPartResult(part, matNr, isX2);

            DefaultTreeNode<TreeNavigatorItem> childNode = new DefaultTreeNode<>(PARTRESULT_TYPE_NODE,
                    new TreeNavigatorItem(matNr, itemText, null), parentNode);

            if (!part.getSubItems().isEmpty()) {
                addNodesRecursive(childNode, part.getSubItems(), true);
            }
        }
    }

    private String matNrOfPartResult(final FieldPerfReportPartResultDTO item) {
        return StringUtils.isEmpty(item.getMaterialNumber())
                ? UNSET_MATERIAL
                : item.getMaterialNumber();
    }

    private String itemTextOfPartResult(final FieldPerfReportPartResultDTO item, String matNr, boolean isX2) {
        StringBuilder itemText = new StringBuilder();
        itemText.append(matNr);
        itemText.append(" (");
        itemText.append(bundle.getString(FIELDPERFREPORTVIEW_PARTRESULT_COUNT));
        if (isX2) {
            itemText.append(" X2");
        }
        itemText.append(ITEM_LABEL_SEPARATOR);
        itemText.append(item.getCnt());
        itemText.append(")");
        return itemText.toString();
    }



    public void onNodeDblClick(TreeNode<TreeNavigatorItem> node) {
        selectedNode = node;
        selectNodeRecursive(rootNode);
        userSession.redirectTo(getCurrentPageURL(), openViewMaterialDialog());
    }

    private void selectNodeRecursive(DefaultTreeNode<?> parentNode) {
        // Auswahl im tree neu setzen (Primefaces verwaltet das selbst und bezieht sich nicht auf den selectedNode, also müssen wir es im tree setzen)
        for (TreeNode<?> child : parentNode.getChildren()) {
            @SuppressWarnings("unchecked")
            DefaultTreeNode<TreeNavigatorItem> childNode = (DefaultTreeNode<TreeNavigatorItem>) child;
            boolean isNodeSelected = childNode.getData().getId().equals(selectedNode.getData().getId());
            child.setSelected(isNodeSelected);
            if (child.getChildCount() > 0) {
                selectNodeRecursive(childNode);
            }
        }
    }


    public String openViewMaterialDialog() {
        if (selectedNode != null && selectedNode.getData() != null && !selectedNode.getData().getId().equals(UNSET_MATERIAL)
                && userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            MaterialListSapDTO material = materialService.findMaterialBySapNumber(selectedNode.getData().getId());
            if (material == null) {
                return "";
            }
            return ViewMaterialDialog.PAGE_INIT_URL + material.getId();
        }

        return "";
    }



    public DefaultTreeNode<String> getRootNode() {
        return rootNode;
    }

    public void setRootNode(DefaultTreeNode<String> rootNode) {
        this.rootNode = rootNode;
    }

    public TreeNode<TreeNavigatorItem> getSelectedNode() {
        return selectedNode;
    }

    public void setSelectedNode(TreeNode<TreeNavigatorItem> selectedNode) {
        this.selectedNode = selectedNode;
    }


    public int getItemCount() {
        return itemCount;
    }

    public String getCurrentPageURL() {
        return currentPageURL;
    }

    public void setCurrentPageURL(String currentPageURL) {
        this.currentPageURL = currentPageURL;
    }

}
