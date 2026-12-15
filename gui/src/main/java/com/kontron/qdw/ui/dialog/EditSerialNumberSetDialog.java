package com.kontron.qdw.ui.dialog;

import static com.kontron.qdw.ui.TranslationKeys.*;
import static com.kontron.qdw.ui.UserSession.*;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.util.*;

import org.primefaces.model.DualListModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.kontron.qdw.boundary.material.SerialNumberSetBoundaryService;
import com.kontron.qdw.boundary.serial.SerialObjectBoundaryService;
import com.kontron.qdw.dto.material.SerialNumberSetUpdateDTO;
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

@Named("editSerialNumberSetDialog")
@ViewScoped
public class EditSerialNumberSetDialog implements Serializable {
    @Generated
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    public static final String PAGE_INIT_URL = "/dialog/EditSerialNumberSetDialog.jsf?faces-redirect=true&selectedObjectId=";
    @Generated
    private SerialNumberSetUpdateDTO serialNumberSet;
    @Generated
    private final transient SerialNumberSetBoundaryService serialNumberSetService;
    @Generated
    private String selectedObjectId;
    @Generated
    private final UserSession userSession;
    @Generated
    private String formTitle = "";
    @Generated
    private transient ResourceBundle bundle;
    @Generated
    private final transient SerialObjectBoundaryService serialObjectService;
    @Generated
    private DualListModel<String> serialObjectsList;
    @Generated
    private String serialObjectsFilterCriterion;

    /**
     * Default constructor
     */
    @Generated
    public EditSerialNumberSetDialog() {
        this.serialNumberSetService = null;
        this.userSession = null;
        this.serialObjectService = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param serialNumberSetService
     * @param userSession
     * @param serialObjectService
     */
    @Inject
    @Generated
    public EditSerialNumberSetDialog(SerialNumberSetBoundaryService serialNumberSetService, UserSession userSession,
            SerialObjectBoundaryService serialObjectService) {
        this.serialNumberSetService = serialNumberSetService;
        this.userSession = userSession;
        this.serialObjectService = serialObjectService;
    }



    /**
     * Initialize dialog
     */
    @Customized
    public void initView() {
        logger.debug("Initialize dialog");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        // Check if user is allowed to open this page!
        if (!userSession.checkAuthorization(true, ROLE_ADMINISTRATOR, ROLE_SUPERUSER)) {
            return;
        }


        try {
            logger.debug("Fetch data for object with id '{}'", selectedObjectId);

            serialNumberSet = serialNumberSetService.getSerialNumberSetForUpdate(selectedObjectId);

            final var serialObjectsSourceList = new ArrayList<String>();
            final ArrayList<String> serialObjectsTargetList = new ArrayList<>(serialNumberSet.getSerialNumbers());
            serialObjectsTargetList.sort(Comparator.naturalOrder());

            serialObjectsList = new DualListModel<>(serialObjectsSourceList, serialObjectsTargetList);


            formTitle = bundle.getString(FORM_EDITSERIALNUMBERSETDIALOG_TITLE) + " '" + selectedObjectId + "'";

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
    public void filterSerialObjects() {
        serialObjectsList = new DualListModel<>(Collections.emptyList(), serialObjectsList.getTarget());

        if (serialObjectsFilterCriterion == null || serialObjectsFilterCriterion.isEmpty()) {
            return;
        }

        try {
            final List<String> serialObjectsSourceList = serialObjectService.findSerialObjects(serialObjectsFilterCriterion);
            serialObjectsSourceList.removeAll(serialObjectsList.getTarget());
            serialObjectsSourceList.sort(Comparator.naturalOrder());

            serialObjectsList = new DualListModel<>(serialObjectsSourceList, serialObjectsList.getTarget());
        }
        catch (final Exception e) {
            logger.error("Error while fetching data for list field 'listSerialObjects'!", e);
        }
    }



    /**
     * @return the model object
     */
    @Generated
    public SerialNumberSetUpdateDTO getSerialNumberSet() {
        return serialNumberSet;
    }

    /**
     * @param serialNumberSet
     */
    @Generated
    public void setSerialNumberSet(SerialNumberSetUpdateDTO serialNumberSet) {
        this.serialNumberSet = serialNumberSet;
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
    public String getSelectedObjectId() {
        return selectedObjectId;
    }

    /**
     * @param selectedObjectId
     */
    @Generated
    public void setSelectedObjectId(String selectedObjectId) {
        this.selectedObjectId = selectedObjectId;
    }

    /**
     * @return the item list
     */
    @Generated
    public DualListModel<String> getSerialObjectsList() {
        return serialObjectsList;
    }

    /**
     * @param serialObjectsList
     */
    @Generated
    public void setSerialObjectsList(DualListModel<String> serialObjectsList) {
        this.serialObjectsList = serialObjectsList;
    }

    /**
     * @return the filter criterion
     */
    @Generated
    public String getSerialObjectsFilterCriterion() {
        return serialObjectsFilterCriterion;
    }

    /**
     * @param serialObjectsFilterCriterion
     */
    @Generated
    public void setSerialObjectsFilterCriterion(String serialObjectsFilterCriterion) {
        this.serialObjectsFilterCriterion = serialObjectsFilterCriterion;
    }

    /**
     * Save model object
     * @return the navigation target
     */
    @Generated
    public String save() {
        try {
            logger.debug("Perform save operation");

            serialNumberSet.setSerialNumbers(serialObjectsList.getTarget());
            serialNumberSetService.updateSerialNumberSet(serialNumberSet);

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
        return EditSerialNumberSetDialog.PAGE_INIT_URL + java.net.URLEncoder.encode(selectedObjectId, java.nio.charset.StandardCharsets.UTF_8);
    }

}
