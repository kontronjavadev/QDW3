package com.kontron.qdw.ui.dialog;

import org.slf4j.*;
import jakarta.faces.context.*;
import com.kontron.qdw.boundary.material.*;
import java.lang.invoke.*;
import static com.kontron.qdw.ui.TranslationKeys.*;
import jakarta.servlet.http.*;
import java.util.*;
import jakarta.faces.view.*;
import static com.kontron.qdw.ui.UserSession.*;
import com.kontron.qdw.ui.*;
import com.kontron.qdw.ui.panel.*;
import com.kontron.qdw.dto.material.*;
import jakarta.inject.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import java.io.*;

@Named("viewSerialNumberSetDialog")
@ViewScoped
public class ViewSerialNumberSetDialog implements Serializable {
    @Generated
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    public static final String PAGE_INIT_URL = "/dialog/ViewSerialNumberSetDialog.jsf?faces-redirect=true&selectedObjectId=";
    @Generated
    private SerialNumberSetViewDTO serialNumberSet;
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
    private final SerialNumberSetSerialObjectsPanel panSerialObjects;

    /**
     * Default constructor
     */
    @Generated
    public ViewSerialNumberSetDialog() {
        this.serialNumberSetService = null;
        this.userSession = null;
        this.panSerialObjects = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param serialNumberSetService
     * @param userSession
     * @param panSerialObjects
     */
    @Inject
    @Generated
    public ViewSerialNumberSetDialog(SerialNumberSetBoundaryService serialNumberSetService, UserSession userSession,
            SerialNumberSetSerialObjectsPanel panSerialObjects) {
        this.serialNumberSetService = serialNumberSetService;
        this.userSession = userSession;
        this.panSerialObjects = panSerialObjects;
    }

    /**
     * @return the model object
     */
    @Generated
    public SerialNumberSetViewDTO getSerialNumberSet() {
        return serialNumberSet;
    }

    /**
     * @param serialNumberSet
     */
    @Generated
    public void setSerialNumberSet(SerialNumberSetViewDTO serialNumberSet) {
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
     * Initialize dialog
     */
    @Generated
    public void initView() {
        logger.debug("Initialize dialog");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        // Check if user is allowed to open this page!
        if (!userSession.checkAuthorization(true, ROLE_ADMINISTRATOR, ROLE_READONLY, ROLE_SUPERUSER))
            return;


        try {
            logger.debug("Fetch data for object with id '{}'", selectedObjectId);

            serialNumberSet = serialNumberSetService.findSerialNumberSetById(selectedObjectId);

            panSerialObjects.setSelectedObjectId(selectedObjectId);
            panSerialObjects.setCurrentPageURL(ViewSerialNumberSetDialog.PAGE_INIT_URL + selectedObjectId);
            panSerialObjects.initView();


            formTitle = bundle.getString(FORM_VIEWSERIALNUMBERSETDIALOG_TITLE) + " '" + selectedObjectId + "'";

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
     * @return the URL of the current page
     */
    @Generated
    public String getCurrentPageURL() {
        return ViewSerialNumberSetDialog.PAGE_INIT_URL + java.net.URLEncoder.encode(selectedObjectId, java.nio.charset.StandardCharsets.UTF_8);
    }

}