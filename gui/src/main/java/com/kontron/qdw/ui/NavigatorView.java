package com.kontron.qdw.ui;

import org.primefaces.model.*;
import jakarta.enterprise.context.*;
import jakarta.faces.context.*;
import net.sourceforge.jbizmo.commons.webclient.primefaces.tree.*;
import org.primefaces.event.NodeCollapseEvent;
import com.kontron.qdw.boundary.util.Constants;
import static com.kontron.qdw.ui.TranslationKeys.*;
import jakarta.servlet.http.*;
import java.util.*;
import org.primefaces.event.NodeExpandEvent;
import static com.kontron.qdw.ui.UserSession.*;
import jakarta.annotation.PostConstruct;
import jakarta.inject.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import java.io.*;
import java.text.MessageFormat;

@Named("navigatorView")
@SessionScoped
public class NavigatorView implements Serializable {
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    private transient DefaultTreeNode<String> root;
    @Generated
    private final UserSession userSession;
    @Generated
    private transient ResourceBundle bundle;

    @Generated
    private static final String FOLDER_TYPE = "folder_type";
    @Generated
    private static final String VIEW_TYPE = "view_type";
    private static final String CHART_TYPE = "chart_type";

    /**
     * Default constructor
     */
    @Generated
    public NavigatorView() {
        this.userSession = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param userSession
     */
    @Inject
    @Generated
    public NavigatorView(UserSession userSession) {
        this.userSession = userSession;
    }

    public void nodeExpanded(NodeExpandEvent event) {
        // workaround, damit das Zuklappen der Listen gemerkt wird
    }

    public void nodeCollapsed(NodeCollapseEvent event) {
        // workaround, damit das Zuklappen der Listen gemerkt wird
    }

    public String getEnv() {
        if (Constants.IS_PROD_ENVIRONMENT) {
            return "";
        }

        return new MessageFormat(bundle.getString(APPLICATION_TITLE_ENVIRONMENT)).format(new Object[] { Constants.ENVIRONMENT });
    }

    /**
     * Initialize tree navigator
     */
    @Generated
    @PostConstruct
    public void init() {
        final FacesContext facesContext = FacesContext.getCurrentInstance();
        final var req = (HttpServletRequest) facesContext.getExternalContext().getRequest();
        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());
        root = new DefaultTreeNode<>("root", null);


        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_USER_ADMINISTRATOR, ROLE_MAINTAINER)) {
            // Form group: Administration
            final var itemGroup0001 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_ADMINISTRATION)), root);
            itemGroup0001.setExpanded(false);

            // User
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_USER_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_USERVIEW_TITLE),
                        req.getContextPath() + "/view/UserView.jsf"), itemGroup0001);

            // Role
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_USER_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_ROLEVIEW_TITLE),
                        req.getContextPath() + "/view/RoleView.jsf"), itemGroup0001);

            // SAP Import
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_MAINTAINER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SAPDATAIMPORT_TITLE),
                        req.getContextPath() + "/view/SapDataImportView.jsf"), itemGroup0001);

            // Repair Import
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_MAINTAINER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRIMPORT_TITLE),
                        req.getContextPath() + "/view/RepairImportView.jsf"), itemGroup0001);

            // Trace BoM Import
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_MAINTAINER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_TRACEBOMIMPORT_TITLE),
                        req.getContextPath() + "/view/TraceBoMImportView.jsf"), itemGroup0001);

            // Rebuild materialized and aggregated tables
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_MAINTAINER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REBUILD_TITLE),
                        req.getContextPath() + "/view/RebuildView.jsf"), itemGroup0001);

            // Notification
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_MAINTAINER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_NOTIFICATIONVIEW_TITLE),
                        req.getContextPath() + "/view/NotificationView.jsf"), itemGroup0001);
        }


        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR)) {
            // Form group: Master data
            final var itemGroup0002 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_MASTER_DATA)), root);
            itemGroup0002.setExpanded(false);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_BUSINESSUNITVIEW_TITLE),
                        req.getContextPath() + "/view/BusinessUnitView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_COUNTRYVIEW_TITLE),
                        req.getContextPath() + "/view/CountryView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_CUSTOMERVIEW_TITLE),
                        req.getContextPath() + "/view/CustomerView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_LOCATIONVIEW_TITLE),
                        req.getContextPath() + "/view/LocationView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALCLASSVIEW_TITLE),
                        req.getContextPath() + "/view/MaterialClassView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALTYPEVIEW_TITLE),
                        req.getContextPath() + "/view/MaterialTypeView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MOVEMENTTYPEVIEW_TITLE),
                        req.getContextPath() + "/view/MovementTypeView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_PLANTVIEW_TITLE),
                        req.getContextPath() + "/view/PlantView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SUPPLIERVIEW_TITLE),
                        req.getContextPath() + "/view/SupplierView.jsf"), itemGroup0002);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_VERTICALSECTORVIEW_TITLE),
                        req.getContextPath() + "/view/VerticalSectorView.jsf"), itemGroup0002);
        }


        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            // Form group: Material
            final var itemGroup0003 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_MATERIAL)), root);
            itemGroup0003.setExpanded(false);

            // Material revision
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALREVISIONVIEW_TITLE),
                        req.getContextPath() + "/view/MaterialRevisionView.jsf"), itemGroup0003);

            // Material
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALVIEW_TITLE),
                        req.getContextPath() + "/view/MaterialView.jsf"), itemGroup0003);
        }


        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY)) {
            // Form group: Serial object
            final var itemGroup0004 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_SERIAL_OBJECT)), root);
            itemGroup0004.setExpanded(false);

            // Aggr. shipment & arrivals
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_AGGREGATEDSHIPMENTARRIVALVIEW_TITLE),
                        req.getContextPath() + "/view/AggregatedShipmentArrivalView.jsf"), itemGroup0004);



            // Aggregated arrivals
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_AGGREGATEDARRIVALVIEW_TITLE),
                        req.getContextPath() + "/view/AggregatedArrivalView.jsf"), itemGroup0004);

            // Last arrivals
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_ARRIVALLASTVIEW_TITLE),
                        req.getContextPath() + "/view/ArrivalLastView.jsf"), itemGroup0004);

            // Arrivals
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALIZEDARRIVALVIEW_TITLE),
                        req.getContextPath() + "/view/MaterializedArrivalView.jsf"), itemGroup0004);

            // Arrivals (Standard)
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_ARRIVALVIEW_TITLE),
                        req.getContextPath() + "/view/ArrivalView.jsf"), itemGroup0004);



            // Aggregated shipments
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_AGGREGATEDSHIPMENTVIEW_TITLE),
                        req.getContextPath() + "/view/AggregatedShipmentView.jsf"), itemGroup0004);

            // Shipments
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALIZEDARRIVALSHIPMENTVIEW_TITLE),
                        req.getContextPath() + "/view/MaterializedArrivalShipmentView.jsf"), itemGroup0004);

            // Shipments (Standard)
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SHIPMENTVIEW_TITLE),
                        req.getContextPath() + "/view/ShipmentView.jsf"), itemGroup0004);

            // Assembly shipments
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALIZEDASSEMBLYSHIPMENTVIEW_TITLE),
                        req.getContextPath() + "/view/MaterializedAssemblyShipmentView.jsf"), itemGroup0004);



            // Trace BoMs
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_TRACEBOMVIEW_TITLE),
                        req.getContextPath() + "/view/TraceBoMView.jsf"), itemGroup0004);

            // Trace BoM items (auf Basis Serial objects mit TraceBoM und items)
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERIALOBJECTTRACEBOMVIEW_TITLE),
                        req.getContextPath() + "/view/SerialObjectTraceBoMView.jsf"), itemGroup0004);



            // Serial objects
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERIALOBJECTVIEW_TITLE),
                        req.getContextPath() + "/view/SerialObjectView.jsf"), itemGroup0004);

            // Serial objects with trace BoM (auf Basis MaterializedArrivalShipment mit TraceBoM)
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERIALOBJECTWITHTRACEBOMVIEW_TITLE),
                        req.getContextPath() + "/view/SerialObjectWithTraceBoMView.jsf"), itemGroup0004);
        }


        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            // Form group: Service
            final var itemGroup0005 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_SERVICE)), root);
            itemGroup0005.setExpanded(false);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR)) {
                // Form group: Master data
                final var itemGroup0006 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_SERVICE_MASTER_DATA)),
                        itemGroup0005);
                itemGroup0006.setExpanded(false);

                // Symptoms
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_FAULTANALYSISVIEW_TITLE),
                            req.getContextPath() + "/view/FaultAnalysisView.jsf"), itemGroup0006);

                // Repair cause codes
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRERRORCODEVIEW_TITLE),
                            req.getContextPath() + "/view/RepairErrorCodeView.jsf"), itemGroup0006);

                // Repair locations
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRLOCATIONVIEW_TITLE),
                            req.getContextPath() + "/view/RepairLocationView.jsf"), itemGroup0006);

                // Repair services
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRSERVICEVIEW_TITLE),
                            req.getContextPath() + "/view/RepairServiceView.jsf"), itemGroup0006);

                // Repair states
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRSTATEVIEW_TITLE),
                            req.getContextPath() + "/view/RepairStateView.jsf"), itemGroup0006);

                // Repair tasks
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_REPAIRTASKVIEW_TITLE),
                            req.getContextPath() + "/view/RepairTaskView.jsf"), itemGroup0006);

                // RMA types
                if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR))
                    new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_RMATYPEVIEW_TITLE),
                            req.getContextPath() + "/view/RMATypeView.jsf"), itemGroup0006);
            }

            // Materialized service orders
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALIZEDSERVICEMESSAGEVIEW_TITLE),
                        req.getContextPath() + "/view/MaterializedServiceMessageView.jsf"), itemGroup0005);

            // Open service orders
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERVICEMESSAGEOPENVIEW_TITLE),
                        req.getContextPath() + "/view/ServiceMessageOpenView.jsf"), itemGroup0005);

            // Service orders (Standard)
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERVICEMESSAGESTANDARDVIEW_TITLE),
                        req.getContextPath() + "/view/ServiceMessageStandardView.jsf"), itemGroup0005);

            // RMAs
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERVICEORDERVIEW_TITLE),
                        req.getContextPath() + "/view/ServiceOrderView.jsf"), itemGroup0005);

            // X2 Notifications
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_X2MESSAGEVIEW_TITLE),
                        req.getContextPath() + "/view/X2MessageView.jsf"), itemGroup0005);

            // Material number set
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_MATERIALNUMBERSETVIEW_TITLE),
                        req.getContextPath() + "/view/MaterialNumberSetView.jsf"), itemGroup0005);

            // Serial number set
            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_SERIALNUMBERSETVIEW_TITLE),
                        req.getContextPath() + "/view/SerialNumberSetView.jsf"), itemGroup0005);
        }

        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_SUPERUSER)) {
            // Form group: System
            final var itemGroup0007 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_SYSTEM)), root);
            itemGroup0007.setExpanded(false);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_SUPERUSER))
                new DefaultTreeNode<>(VIEW_TYPE, new TreeNavigatorItem(bundle.getString(FORM_EWSENTRYVIEW_TITLE),
                        req.getContextPath() + "/view/EWSEntryView.jsf"), itemGroup0007);
        }

        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            // Form group: Special reports
            final var itemGroup0008 = new DefaultTreeNode<>(FOLDER_TYPE, new TreeNavigatorItem(bundle.getString(FG_TOP_SPECIAL_REPORTS)), root);
            itemGroup0008.setExpanded(false);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(CHART_TYPE, new TreeNavigatorItem(bundle.getString(FORM_FIELDPERFREPORT_TITLE),
                        req.getContextPath() + "/view/FieldPerfReport.jsf"), itemGroup0008);

            if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
                new DefaultTreeNode<>(CHART_TYPE, new TreeNavigatorItem(bundle.getString(FORM_TRACEBOMREPORT_TITLE),
                        req.getContextPath() + "/view/TraceBoMReport.jsf"), itemGroup0008);
        }
    }

    /**
     * @return the root element of the tree
     */
    @Generated
    public DefaultTreeNode<String> getRoot() {
        return root;
    }

    public void selectNode(String className) {
        selectNodeRecursive(root, "/" + className + ".jsf");
    }

    private boolean selectNodeRecursive(DefaultTreeNode<?> parentNode, String link) {
        // Auswahl im tree neu setzen (Primefaces verwaltet das selbst und bezieht sich nicht auf den selectedNode, also müssen wir es im tree setzen)
        boolean isParentExpanded = false;
        for (TreeNode<?> child : parentNode.getChildren()) {
            @SuppressWarnings("unchecked")
            DefaultTreeNode<TreeNavigatorItem> childNode = (DefaultTreeNode<TreeNavigatorItem>) child;

            // node#data#link ist null bei Ordnern
            boolean isNodeSelected = childNode.getData().getLink() != null && childNode.getData().getLink().endsWith(link);
            isParentExpanded |= isNodeSelected;
            child.setSelected(isNodeSelected);
            if (child.getChildCount() > 0) {
                isParentExpanded |= selectNodeRecursive(childNode, link);
            }
        }

        if (isParentExpanded) {
            parentNode.setExpanded(true);
        }
        return isParentExpanded;
    }

    public void deselectAllNodes() {
        deselectAllNodesRecursive(root);
    }

    private void deselectAllNodesRecursive(DefaultTreeNode<?> parentNode) {
        // Auswahl im tree löschen
        for (TreeNode<?> child : parentNode.getChildren()) {
            @SuppressWarnings("unchecked")
            DefaultTreeNode<TreeNavigatorItem> childNode = (DefaultTreeNode<TreeNavigatorItem>) child;

            // node#data#link ist null bei Ordnern
            child.setSelected(false);
            if (child.getChildCount() > 0) {
                deselectAllNodesRecursive(childNode);
            }
        }
    }
    
}
