package com.kontron.qdw.ui.dialog;

import static com.kontron.qdw.ui.TranslationKeys.*;
import static com.kontron.qdw.ui.UserSession.*;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.primefaces.model.DualListModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.kontron.qdw.boundary.material.MaterialBoundaryService;
import com.kontron.qdw.boundary.material.MaterialNumberSetBoundaryService;
import com.kontron.qdw.dto.material.MaterialListDTO;
import com.kontron.qdw.dto.material.MaterialNumberSetUpdateDTO;
import com.kontron.qdw.ui.UserSession;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import net.sourceforge.jbizmo.commons.webclient.primefaces.util.MessageUtil;

@Named("editMaterialNumberSetDialog")
@ViewScoped
public class EditMaterialNumberSetDialog implements Serializable {
    @Generated
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    public static final String PAGE_INIT_URL = "/dialog/EditMaterialNumberSetDialog.jsf?faces-redirect=true&selectedObjectId=";
    @Generated
    private MaterialNumberSetUpdateDTO materialNumberSet;
    @Generated
    private final transient MaterialNumberSetBoundaryService materialNumberSetService;
    @Generated
    private long selectedObjectId;
    @Generated
    private final UserSession userSession;
    @Generated
    private String formTitle = "";
    @Generated
    private transient ResourceBundle bundle;
    @Generated
    private final transient MaterialBoundaryService materialService;
    @Generated
    private DualListModel<MaterialListDTO> materialsList;
    @Generated
    private String materialsFilterCriterion;
    private Map<String, MaterialListDTO> materialCache = new HashMap<>();



    /**
     * Default constructor
     */
    @Generated
    public EditMaterialNumberSetDialog() {
        this.materialNumberSetService = null;
        this.userSession = null;
        this.materialService = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param materialNumberSetService
     * @param userSession
     * @param materialService
     */
    @Inject
    @Generated
    public EditMaterialNumberSetDialog(MaterialNumberSetBoundaryService materialNumberSetService, UserSession userSession,
            MaterialBoundaryService materialService) {
        this.materialNumberSetService = materialNumberSetService;
        this.userSession = userSession;
        this.materialService = materialService;
    }



    /**
     * Initialize dialog
     */
    @Customized
    public void initView() {
        logger.debug("Initialize dialog");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        // Check if user is allowed to open this page!
        if (!userSession.checkAuthorization(true, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            return;
        }


        try {
            logger.debug("Fetch data for object with id '{}'", selectedObjectId);

            materialNumberSet = materialNumberSetService.getMaterialNumberSetForUpdate(selectedObjectId);

            final var materialsSourceList = new ArrayList<MaterialListDTO>();
            final ArrayList<MaterialListDTO> materialsTargetList = new ArrayList<>(materialNumberSet.getMaterials());
            materialsTargetList.sort(Comparator.comparing(MaterialListDTO::getMaterialNumber));

            materialsList = new DualListModel<>(materialsSourceList, materialsTargetList);
            materialCache.clear();
            materialCache.putAll(materialsTargetList.stream()
                    .collect(Collectors.toMap(MaterialListDTO::getMaterialNumber, Function.identity())));


            formTitle = bundle.getString(FORM_EDITMATERIALNUMBERSETDIALOG_TITLE) + " '" + selectedObjectId + "'";

            logger.debug("Dialog initialization finished");
        }
        catch (final Exception e) {
            logger.error("Dialog initialization failed!", e);

            final FacesContext facesContext = FacesContext.getCurrentInstance();

            try {
                final String errorMessage = bundle.getString(DIALOG_INIT_FAIL);

                facesContext.getExternalContext().responseSendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, errorMessage);
            }
            catch (final Exception ex) {
                logger.error("Failed to send error code!", ex);
            }

            facesContext.responseComplete();
        }
    }

    /**
     * Perform filter operation
     */
    @Customized
    public void filterMaterials() {
        List<MaterialListDTO> selectedMaterials = materialsList.getTarget();
        try {
            final List<MaterialListDTO> materialsSourceList = materialService.findMaterials(materialsFilterCriterion);

            materialCache.clear();
            materialCache.putAll(materialsSourceList.stream()
                    .collect(Collectors.toMap(MaterialListDTO::getMaterialNumber, Function.identity())));
            materialCache.putAll(selectedMaterials.stream()
                    .collect(Collectors.toMap(MaterialListDTO::getMaterialNumber, Function.identity())));

            materialsSourceList.removeAll(selectedMaterials);
            materialsSourceList.sort(Comparator.comparing(MaterialListDTO::getMaterialNumber));
            materialsList = new DualListModel<>(materialsSourceList, selectedMaterials);
        }
        catch (final Exception e) {
            logger.error("Error while fetching data for list field 'listMaterials'!", e);
            materialsList = new DualListModel<>(Collections.emptyList(), selectedMaterials);
        }
    }

    /** getAsObject() des Converters ruft diese Methode auf, um nicht für jeden Eintrag eine DB-Abfrage machen zu müssen. */
    public MaterialListDTO getMatDtoFromCache(String submittedValue) {
        return materialCache.get(submittedValue);
    }



    /**
     * @return the model object
     */
    @Generated
    public MaterialNumberSetUpdateDTO getMaterialNumberSet() {
        return materialNumberSet;
    }

    /**
     * @param materialNumberSet
     */
    @Generated
    public void setMaterialNumberSet(MaterialNumberSetUpdateDTO materialNumberSet) {
        this.materialNumberSet = materialNumberSet;
    }

    /**
     * @return the form title
     */
    @Generated
    public String getFormTitle() {
        return formTitle;
    }

    /**
     * @param formTitle
     */
    @Generated
    public void setFormTitle(String formTitle) {
        this.formTitle = formTitle;
    }

    /**
     * @return the ID of the selected object
     */
    @Generated
    public long getSelectedObjectId() {
        return selectedObjectId;
    }

    /**
     * @param selectedObjectId
     */
    @Generated
    public void setSelectedObjectId(long selectedObjectId) {
        this.selectedObjectId = selectedObjectId;
    }

    /**
     * @return the item list
     */
    @Generated
    public DualListModel<MaterialListDTO> getMaterialsList() {
        return materialsList;
    }

    /**
     * @param materialsList
     */
    @Generated
    public void setMaterialsList(DualListModel<MaterialListDTO> materialsList) {
        this.materialsList = materialsList;
    }

    /**
     * @return the filter criterion
     */
    @Generated
    public String getMaterialsFilterCriterion() {
        return materialsFilterCriterion;
    }

    /**
     * @param materialsFilterCriterion
     */
    @Generated
    public void setMaterialsFilterCriterion(String materialsFilterCriterion) {
        this.materialsFilterCriterion = materialsFilterCriterion;
    }

    /**
     * Save model object
     * @return the navigation target
     */
    @Generated
    public String save() {
        try {
            logger.debug("Perform save operation");

            materialNumberSet.setMaterials(materialsList.getTarget());
            materialNumberSetService.updateMaterialNumberSet(materialNumberSet);

            return userSession.getLastPage();
        }
        catch (final Exception e) {
            logger.error("Error while performing save operation!", e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_SAVE_FAIL, e);
            return "";
        }
    }

    /**
     * @return the URL of the current page
     */
    @Generated
    public String getCurrentPageURL() {
        return EditMaterialNumberSetDialog.PAGE_INIT_URL + selectedObjectId;
    }

}
