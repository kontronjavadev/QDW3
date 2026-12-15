package com.kontron.qdw.ui.view;

import org.apache.commons.lang3.StringUtils;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.model.DualListModel;
import net.sourceforge.jbizmo.commons.webclient.primefaces.search.*;
import static com.kontron.qdw.ui.TranslationKeys.*;
import com.kontron.qdw.boundary.service.*;
import com.kontron.qdw.dto.service.*;
import java.text.*;
import static com.kontron.qdw.ui.UserSession.*;
import jakarta.faces.model.*;
import jakarta.inject.*;
import net.sourceforge.jbizmo.commons.search.dto.*;
import java.io.*;
import com.kontron.qdw.boundary.base.*;
import org.slf4j.*;
import com.kontron.qdw.boundary.material.*;
import java.lang.invoke.*;
import com.kontron.qdw.ui.dialog.*;
import com.kontron.qdw.ui.view.util.OnCompleteHelper;
import com.kontron.qdw.ui.view.util.SuperView;
import com.kontron.util.text.StringUtil;

import net.sourceforge.jbizmo.commons.webclient.primefaces.util.*;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

import java.util.*;
import java.util.stream.Collectors;

import jakarta.faces.view.*;
import com.kontron.qdw.ui.*;
import com.kontron.qdw.service.*;

import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Named("serviceMessageStandardView")
@ViewScoped
public class ServiceMessageStandardView extends SuperView implements Serializable {
    @Generated
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    private List<ServiceMessageStandardSearchDTO> serviceMessagesList = new ArrayList<>();
    @Generated
    private final UserSession userSession;
    @Generated
    private transient ResourceBundle bundle;
    @Generated
    private final transient ServiceMessageBoundaryService serviceMessageService;
    @Generated
    public static final String PAGE_URL = "/view/ServiceMessageStandardView.jsf?faces-redirect=true";
    @Generated
    private String formTitle = "";
    @Generated
    private long countResult;
    @Generated
    private final transient CustomerBoundaryService customerService;
    @Generated
    private final transient CountryBoundaryService countryService;
    @Generated
    private final transient MaterialBoundaryService materialService;
    @Generated
    private final transient RepairStateBoundaryService repairStateService;
    @Generated
    private final transient RepairErrorCodeBoundaryService repairErrorCodeService;
    @Generated
    private final transient RepairServiceBoundaryService repairServiceService;
    @Generated
    private final transient SupplierBoundaryService supplierService;

    private final transient FaultAnalysisBoundaryService faultAnalysisService;
    private final transient MaterialTypeBoundaryService matTypeService;
    private final transient RMATypeBoundaryService rMATypeService;
    private final transient RepairTaskBoundaryService repairTaskService;

    private List<ServiceMessageStandardSearchDTO> selectedObjects = new ArrayList<>();
    private String errorId;


    @Generated
    public static final String VIEW_ID = "com.kontron.qdw.ui.view.ServiceMessageStandardView";
    @Generated
    private final transient SavedQueryService queryManager;
    @Generated
    private String savedQueryName;
    @Generated
    private String selectedSavedQuery;


    @Generated
    public ServiceMessageStandardView() {
        userSession = null;
        serviceMessageService = null;
        customerService = null;
        countryService = null;
        materialService = null;
        repairStateService = null;
        repairErrorCodeService = null;
        repairServiceService = null;
        supplierService = null;

        faultAnalysisService = null;
        matTypeService = null;
        rMATypeService = null;
        repairTaskService = null;

        queryManager = null;
    }

    @Inject
    @Generated
    public ServiceMessageStandardView(UserSession userSession, ServiceMessageBoundaryService serviceMessageService,
            CustomerBoundaryService customerService, CountryBoundaryService countryService, MaterialBoundaryService materialService,
            RepairStateBoundaryService repairStateService, RepairErrorCodeBoundaryService repairErrorCodeService,
            RepairServiceBoundaryService repairServiceService, SupplierBoundaryService supplierService,
            FaultAnalysisBoundaryService faultAnalysisService, MaterialTypeBoundaryService matTypeService, RMATypeBoundaryService rMATypeService,
            RepairTaskBoundaryService repairTaskService, SavedQueryService queryManager, NavigatorView navigatorView) {
        navigatorView.selectNode(this.getClass().getSimpleName());

        this.userSession = userSession;
        this.serviceMessageService = serviceMessageService;
        this.customerService = customerService;
        this.countryService = countryService;
        this.materialService = materialService;
        this.repairStateService = repairStateService;
        this.repairErrorCodeService = repairErrorCodeService;
        this.repairServiceService = repairServiceService;
        this.supplierService = supplierService;
        this.faultAnalysisService = faultAnalysisService;
        this.matTypeService = matTypeService;
        this.rMATypeService = rMATypeService;
        this.repairTaskService = repairTaskService;

        this.queryManager = queryManager;
    }



    /**
     * Initialize view
     */
    @Customized
    public void initView() {
        logger.debug("Initialize view");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        // Check if user is allowed to open this page!
        if (!userSession.checkAuthorization(true, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER)) {
            return;
        }


        formTitle = bundle.getString(FORM_SERVICEMESSAGESTANDARDVIEW_TITLE);

        if (searchObj == null) {
            // Check if previous search exists!
            final SearchDTO lastSearch = queryManager.getLastQuery(userSession.getPrincipal().getId(), VIEW_ID);
            if (lastSearch != null) {
                searchObj = lastSearch;
                prepareAfterLoad();
            }
            else {
                initSearchObject();
            }
        }

        initProperties();
        fetchServiceMessages();

        logger.debug("View initialization finished");
    }

    /**
     * Initialize search object
     */
    @Customized
    public void initSearchObject() {
        searchObj = new SearchDTO();
        int colOrderId = -1;

        // Initialize search object
        searchObj.setMaxResult(1000);
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setCount(false);

        refreshFormatSettings();

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_ID,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_ID), SearchFieldDataTypeEnum.LONG, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERVICEORDERCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERVICEORDERCODE), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_PLANTCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_PLANTCODE), SearchFieldDataTypeEnum.STRING, 80);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERIALOBJECTSERIALNUMBER,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERIALOBJECTSERIALNUMBER), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERVORDCUSTOMERNAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERVORDCUSTOMERNAME), SearchFieldDataTypeEnum.STRING, 200);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERVORDCUSTCOUNTRYNAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERVORDCUSTCOUNTRYNAME), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATMATERIALNUMBER,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATMATERIALNUMBER), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATSAPNUMBER,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATSAPNUMBER), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATSHORTTEXT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATSHORTTEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATOWNERLOCATIONCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATOWNERLOCATIONCODE), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATMATERIALTYPECODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATMATERIALTYPECODE), SearchFieldDataTypeEnum.STRING, 80);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVMATMATERIALCLASSCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVMATMATERIALCLASSCODE), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_MATREVREVISIONNUMBER,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_MATREVREVISIONNUMBER), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERVICEORDERCOMMENT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERVICEORDERCOMMENT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRSTATENAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRSTATENAME), SearchFieldDataTypeEnum.STRING, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRERRORCODEGROUPNAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRERRORCODEGROUPNAME), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRERRORCODENAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRERRORCODENAME), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRERRORCODESHORTTEXT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRERRORCODESHORTTEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRLOCATIONCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRLOCATIONCODE), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_RMATYPECODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_RMATYPECODE), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRSERVICENAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRSERVICENAME), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_FAULTANALYSISCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_FAULTANALYSISCODE), SearchFieldDataTypeEnum.STRING, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_FAULTANALYSISSHORTTEXT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_FAULTANALYSISSHORTTEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRTASKCODE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRTASKCODE), SearchFieldDataTypeEnum.STRING, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRTASKSHORTTEXT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_REPAIRTASKSHORTTEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_EXTERNALSUPPLIERNAME,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_EXTERNALSUPPLIERNAME), SearchFieldDataTypeEnum.STRING, 200);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_ERRORID,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_ERRORID), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_ORIGIN,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_ORIGIN), SearchFieldDataTypeEnum.STRING, 150);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_DESIGNATOR,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_DESIGNATOR), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_DEFECTCOMPONENT,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_DEFECTCOMPONENT), SearchFieldDataTypeEnum.STRING, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_INTERNALREPORT,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_INTERNALREPORT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_EXTERNALREPORT,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_EXTERNALREPORT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_CUSTOMERREPORT,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_CUSTOMERREPORT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_CUSTOMERFAILURE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_CUSTOMERFAILURE), SearchFieldDataTypeEnum.BOOLEAN, 80);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_BASICSTARTDATE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_BASICSTARTDATE), SearchFieldDataTypeEnum.LOCAL_DATE, 100, false);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_BASICFINISHDATE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_BASICFINISHDATE), SearchFieldDataTypeEnum.LOCAL_DATE, 100, false);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_INTERNALARRIVALDATE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_INTERNALARRIVALDATE), SearchFieldDataTypeEnum.LOCAL_DATE, 110, false);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_INTERNALSHIPMENTDATE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_INTERNALSHIPMENTDATE), SearchFieldDataTypeEnum.LOCAL_DATE, 110, false);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_EPIDEMICFAILURE,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_EPIDEMICFAILURE), SearchFieldDataTypeEnum.BOOLEAN, 80);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_ANALYSISTEXT,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_ANALYSISTEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_DELIVERYNOTENUMBER,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_DELIVERYNOTENUMBER), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_SERVICEMESSAGEID,
                bundle.getString(COL_SERVICEMESSAGESTANDARDVIEW_SERVICEMESSAGEID), SearchFieldDataTypeEnum.STRING, 100);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_CAUSETEXT,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_CAUSETEXT), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_REPAIRDESCRIPTION,
                bundle.getString(LBL_ATTR_SERVICEMESSAGE_REPAIRDESCRIPTION), SearchFieldDataTypeEnum.STRING, 250);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_CREATIONDATE,
                bundle.getString(LBL_ATTR_ABSTRACTENTITYWITHID_CREATIONDATE), SearchFieldDataTypeEnum.LOCAL_DATE_TIME, 120);

        new JSFSearchFieldDTO(searchObj, ++colOrderId, ServiceMessageStandardSearchDTO.SELECT_LASTUPDATE,
                bundle.getString(LBL_ATTR_ABSTRACTENTITYWITHID_LASTUPDATE), SearchFieldDataTypeEnum.LOCAL_DATE_TIME, 120);


        visibleFields = new DualListModel<>();
        visibleFields.setSource(new ArrayList<>());
        visibleFields.setTarget(new ArrayList<>());

        for (final SearchFieldDTO d : searchObj.getSearchFields()) {
            if (!d.isVisible()) {
                visibleFields.getSource().add(d);
            }
            else {
                visibleFields.getTarget().add(d);
            }
        }
    }

    /**
     * Perform data fetch operation
     */
    @Customized
    public void fetchServiceMessages() {
        logger.debug("Perform data fetch operation");

        try {
            preSearch();
        }
        catch (final SearchInputFieldValidationException e) {
            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_INFO, SEARCH_INPUT_VALIDATION, "", e.getSearchFieldName());
            return;
        }

        refreshFormatSettings();
        setCountFilterDependent(2);

        try {
            serviceMessagesList = serviceMessageService.searchAllServiceMessagesStandard(searchObj);

            if (searchObj.isCount()) {
                countResult = serviceMessageService.countAllServiceMessagesStandard(searchObj);
            }

            queryManager.saveQuery(userSession.getPrincipal().getId(), VIEW_ID, null, searchObj);
        }
        catch (final Exception e) {
            logger.error("Error while fetching data!", e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_FETCH_FAIL, e);
        }
        finally {
            postSearch();
        }
    }

    @Override
    protected String getViewName() {
        return VIEW_ID;
    }

    @Override
    public void resetSearchObject() {
        initSearchObject();
        fetchServiceMessages();
    }

    /**
     * Create copy of selected element
     * @return the navigation target
     */
    @Customized
    public String copy() {
        try {
            logger.debug("Create a copy of the selected object with id '{}'", selectedObjects.getFirst().getId());

            serviceMessageService.copy(selectedObjects.getFirst().getId(), userSession.getPrincipal().getId());
        }
        catch (final Exception e) {
            logger.error("Error while creating a copy of the selected object!", e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_COPY_FAIL, e);
            return "";
        }

        fetchServiceMessages();
        return "";
    }

    /**
     * Delete selected elements
     */
    @Customized
    public void deleteServiceMessage() {
        try {
            if (logger.isDebugEnabled()) {
                logger.debug("Delete {} selected objects with id '{}'", selectedObjects.size(),
                        StringUtil.collectionToString(selectedObjects, ", ", ""));
            }

            selectedObjects.stream()
                    .map(ServiceMessageStandardSearchDTO::getId)
                    .forEach(serviceMessageService::deleteServiceMessage);
        }
        catch (final Exception e) {
            logger.error("Error while deleting selected objects!", e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_DELETE_FAIL, e);
        }

        fetchServiceMessages();
    }

    public String getDeleteQuestion() {
        if (selectedObjects.size() == 1) {
            return bundle.getString(DIALOG_DELETE_QUESTION);
        }
        return new MessageFormat(bundle.getString(DIALOG_DELETE_N_QUESTION)).format(new Object[] { selectedObjects.size() });
    }

    /**
     * @return the selected items
     */
    public List<ServiceMessageStandardSearchDTO> getSelectedObjects() {
        return selectedObjects;
    }

    /**
     * @param selectedObjects
     */
    public void setSelectedObjects(List<ServiceMessageStandardSearchDTO> selectedObjects) {
        this.selectedObjects = selectedObjects;
    }

    public String getErrorId() {
        return errorId;
    }

    public void setErrorId(String errorId) {
        this.errorId = errorId;
    }

    public void clearErrorId() {
        errorId = null;
    }

    public void executeSettingErrorId() {
        if (selectedObjects.isEmpty()) {
            return;
        }
        // Leerstring in null wandeln und Speicherung durchführen, um auf diesem Weg eine gesetzte error id wieder zu löschen
        errorId = StringUtils.trimToNull(errorId);

        Set<Long> srvMsgIds = new TreeSet<>();
        // error id in bereits gelesenen Objekten setzen, da per ajax und somit nicht erneut aus der DB gelesen wird
        selectedObjects.stream()
                .forEach(srvMsg -> {
                    srvMsg.setErrorId(errorId);
                    srvMsgIds.add(srvMsg.getId()); // transaction id
                });

        logger.atInfo().setMessage("Set error id '{}' for selected service order transaction ids {}")
                .addArgument(errorId)
                .addArgument(() -> srvMsgIds.stream().map(Object::toString).collect(Collectors.joining(", ", "{", "}")))
                .log();

        serviceMessageService.batchSetErrorId(srvMsgIds, errorId);
    }



    /**
     * Handle single click event: set selection to reselect after switching to another view and back to this view.
     */
    public void onClick() {
        // onClickId(serviceMessagesList, ServiceMessageStandardSearchDTO::getId, this::setSelectedObject);
        DataTable d = (DataTable) FacesContext.getCurrentInstance().getViewRoot().findComponent("form:panData");
        if (d == null) {
            return;
        }
        try {
            String[] split = d.getSelectedRowKeysAsString().split(",");
            Set<Long> selecedRowKeysAsLong = Arrays.stream(split)
                    .map(Long::parseLong)
                    .collect(Collectors.toSet());
            selectedObjects.clear();
            selectedObjects.addAll(serviceMessagesList.stream()
                    .filter(dto -> selecedRowKeysAsLong.contains(dto.getId()))
                    .collect(Collectors.toList()));
        }
        catch (NumberFormatException nfe) {
        }
    }

    /**
     * Open dialog
     * @return the navigation target of the last selected
     */
    @Customized
    public String openViewServiceMessageDialog() {
        var url = "";

        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY)) {
            url = ViewServiceMessageDialog.PAGE_INIT_URL + selectedObjects.getLast().getId();
        }

        return url;
    }



    @Customized
    public List<String> onCompleteCustomerName(String searchText) {
        return OnCompleteHelper.onCompleteCustomerName(customerService, searchText);
    }

    @Customized
    public List<String> onCompleteCountryName(String searchText) {
        return OnCompleteHelper.onCompleteCountryName(countryService, searchText);
    }

    @Customized
    public List<String> onCompleteMaterialMaterialNumber(String searchText) {
        return OnCompleteHelper.onCompleteMaterialNumber(materialService, searchText);
    }

    @Customized
    public List<String> onCompleteRepairStateName(String searchText) {
        return OnCompleteHelper.onCompleteRepairStateName(repairStateService, searchText);
    }

    @Customized
    public List<String> onCompleteRepairErrorCodeName(String searchText) {
        return OnCompleteHelper.onCompleteRepairErrorCodeName(repairErrorCodeService, searchText);
    }

    @Customized
    public List<String> onCompleteRepairServiceName(String searchText) {
        return OnCompleteHelper.onCompleteRepairServiceName(repairServiceService, searchText);
    }

    @Customized
    public List<String> onCompleteSupplierName(String searchText) {
        return OnCompleteHelper.onCompleteSupplierName(supplierService, searchText);
    }

    public List<String> onCompleteSapNumber(String searchText) {
        return OnCompleteHelper.onCompleteSapNumber(materialService, searchText);
    }

    public List<String> onCompleteMatTypeCode(String searchText) {
        return OnCompleteHelper.onCompleteMatTypeCode(matTypeService, searchText);
    }

    public List<String> onCompleteRepairErrorCodeGroupName(String searchText) {
        return OnCompleteHelper.onCompleteRepairErrorCodeGroupName(repairErrorCodeService, searchText);
    }

    public List<String> onCompleteRmaTypeCode(String searchText) {
        return OnCompleteHelper.onCompleteRmaTypeCode(rMATypeService, searchText);
    }

    public List<String> onCompleteSymptomCode(String query) {
        return OnCompleteHelper.onCompleteSymptomCode(faultAnalysisService, query);
    }

    public List<String> onCompleteRepairTaskCode(String searchText) {
        return OnCompleteHelper.onCompleteRepairTaskCode(repairTaskService, searchText);
    }



    /**
     * @return the list of elements
     */
    @Generated
    public Collection<ServiceMessageStandardSearchDTO> getServiceMessagesList() {
        return serviceMessagesList;
    }

    /**
     * Event that will be fired if user performs a double-click on a grid row
     */
    @Generated
    public void onDoubleClick() {
        logger.debug("Handle double-click event");

        userSession.redirectTo(getCurrentPageURL(), openViewServiceMessageDialog());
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
     * @return the result of the count operation
     */
    @Generated
    public long getCountResult() {
        return countResult;
    }

    /**
     * @return the name of the query
     */
    @Generated
    public String getSavedQueryName() {
        return savedQueryName;
    }

    /**
     * @param savedQueryName
     */
    @Generated
    public void setSavedQueryName(String savedQueryName) {
        this.savedQueryName = savedQueryName;
    }

    /**
     * @return the name of the selected saved query
     */
    @Override
    @Generated
    public String getSelectedSavedQuery() {
        return selectedSavedQuery;
    }

    /**
     * @param selectedSavedQuery
     */
    @Generated
    public void setSelectedSavedQuery(String selectedSavedQuery) {
        this.selectedSavedQuery = selectedSavedQuery;
    }

    /**
     * @return the URL of the current page
     */
    @Generated
    public String getCurrentPageURL() {
        return PAGE_URL;
    }

    /**
     * Refresh format settings from user session
     */
    @Generated
    public void refreshFormatSettings() {
        searchObj.setDateFormat(userSession.getDateFormat());
        searchObj.setDateTimeFormat(userSession.getDateTimeFormat());
        searchObj.setNumberFormat(userSession.getNumberFormat());
        searchObj.setDecimalSeparator(DecimalFormatSymbols.getInstance(userSession.getLocale()).getDecimalSeparator());
        searchObj.setGroupingSeparator(DecimalFormatSymbols.getInstance(userSession.getLocale()).getGroupingSeparator());
    }

    /**
     * Perform count operation
     */
    @Generated
    public void countRecords() {
        logger.debug("Perform count operation");

        try {
            preSearch();
        }
        catch (final SearchInputFieldValidationException e) {
            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_INFO, SEARCH_INPUT_VALIDATION, "", e.getSearchFieldName());
            return;
        }

        refreshFormatSettings();

        try {
            countResult = serviceMessageService.countAllServiceMessagesStandard(searchObj);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_INFO, OPERATION_COUNT_RESULT, "", countResult);
        }
        catch (final Exception e) {
            logger.error("Error while performing count operation!", e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, OPERATION_COUNT_FAIL, e);
        }
        finally {
            postSearch();
        }
    }

    /**
     * Save new query
     */
    @Generated
    public void saveNewQuery() {
        if (savedQueryName.isEmpty()) {
            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, SAVED_QUERY_EMPTY_NAME);
            return;
        }

        if (savedQueryName.equals(SavedQueryService.LAST_QUERY_TITLE)) {
            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, SAVED_QUERY_ILLEGAL_NAME);
            return;
        }

        logger.debug("Save new query");

        queryManager.saveQuery(userSession.getPrincipal().getId(), VIEW_ID, savedQueryName, searchObj);
        MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_INFO, SAVED_QUERY_NEW_SUCCESS, "", savedQueryName);
    }

    /**
     * @return an array containing all saved queries
     */
    @Generated
    public SelectItem[] getSavedQueries() {
        logger.debug("Load saved queries");

        final Collection<String> savedQueries = queryManager.getSavedQueries(userSession.getPrincipal().getId(), VIEW_ID);
        final var items = new SelectItem[savedQueries.size()];
        int i = 0;

        for (final String item : savedQueries) {
            items[i++] = new SelectItem(item, item);
        }

        return items;
    }

    /**
     * Delete saved query
     */
    @Generated
    public void deleteSavedQuery() {
        if (selectedSavedQuery == null) {
            return;
        }

        logger.debug("Delete saved query");

        queryManager.deleteSavedQuery(userSession.getPrincipal().getId(), VIEW_ID, selectedSavedQuery);

        MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_INFO, SAVED_QUERY_DELETE_SUCCESS, "", selectedSavedQuery);
        selectedSavedQuery = null;
    }

    /**
     * Run selected saved query
     */
    @Generated
    public void runSavedQuery() {
        if (selectedSavedQuery == null) {
            return;
        }

        logger.debug("Run saved query");

        searchObj = queryManager.getSavedQuery(userSession.getPrincipal().getId(), VIEW_ID, selectedSavedQuery);

        prepareAfterLoad();
        fetchServiceMessages();
    }

}
