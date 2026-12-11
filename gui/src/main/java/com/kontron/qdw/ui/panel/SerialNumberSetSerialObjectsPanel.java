package com.kontron.qdw.ui.panel;

import org.slf4j.*;
import com.kontron.qdw.boundary.material.*;
import java.lang.invoke.*;
import com.kontron.qdw.ui.dialog.*;
import com.kontron.qdw.ui.view.util.CopyClipboard;

import static com.kontron.qdw.ui.TranslationKeys.*;
import net.sourceforge.jbizmo.commons.webclient.primefaces.util.*;
import jakarta.faces.application.FacesMessage;
import java.util.*;
import com.kontron.qdw.dto.serial.*;
import jakarta.faces.view.*;
import static com.kontron.qdw.ui.UserSession.*;
import com.kontron.qdw.ui.*;
import jakarta.inject.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import java.io.*;

@Named("serialNumberSetSerialObjectsPanel")
@ViewScoped
public class SerialNumberSetSerialObjectsPanel extends CopyClipboard implements Serializable {
    @Generated
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    private List<SerialNumberSetSerialObjectsDTO> serialObjectsList = new ArrayList<>();
    @Generated
    private SerialNumberSetSerialObjectsDTO selItemOfSerialObjects;
    @Generated
    private final UserSession userSession;
    @Generated
    private transient ResourceBundle bundle;
    @Generated
    private String selectedObjectId;
    @Generated
    private String currentPageURL;
    @Generated
    private final transient SerialNumberSetBoundaryService serialNumberSetService;

    /**
     * Default constructor
     */
    @Generated
    public SerialNumberSetSerialObjectsPanel() {
        this.userSession = null;
        this.serialNumberSetService = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param userSession
     * @param serialNumberSetService
     */
    @Inject
    @Generated
    public SerialNumberSetSerialObjectsPanel(UserSession userSession, SerialNumberSetBoundaryService serialNumberSetService) {
        this.userSession = userSession;
        this.serialNumberSetService = serialNumberSetService;
    }

    /**
     * @return the list of elements
     */
    @Generated
    public Collection<SerialNumberSetSerialObjectsDTO> getSerialObjectsList() {
        return serialObjectsList;
    }

    /**
     * @return the selected item
     */
    @Generated
    public SerialNumberSetSerialObjectsDTO getSelItemOfSerialObjects() {
        return selItemOfSerialObjects;
    }

    /**
     * @param selItemOfSerialObjects
     */
    @Generated
    public void setSelItemOfSerialObjects(SerialNumberSetSerialObjectsDTO selItemOfSerialObjects) {
        this.selItemOfSerialObjects = selItemOfSerialObjects;
    }

    /**
     * @return the URL of the page this grid panel is included in
     */
    @Generated
    public String getCurrentPageURL() {
        return currentPageURL;
    }

    /**
     * @param currentPageURL
     */
    @Generated
    public void setCurrentPageURL(String currentPageURL) {
        this.currentPageURL = currentPageURL;
    }

    /**
     * @return the ID of the selected parent object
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
     * Event that will be fired if user performs a double-click on a grid row
     */
    @Generated
    public void onSerialObjectsGridDoubleClick() {
        logger.debug("Handle double-click event");

        userSession.redirectTo(getCurrentPageURL(), openViewSerialObjectDialog());
    }

    /**
     * Open dialog
     * @return the navigation target
     */
    @Generated
    public String openAssemblyCheckDialog() {
        var url = "";

        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY)) {
            url = AssemblyCheckDialog.PAGE_INIT_URL + selItemOfSerialObjects.getId();
        }

        return url;
    }

    /**
     * Open dialog
     * @return the navigation target
     */
    @Generated
    public String openViewSerialObjectDialog() {
        var url = "";

        if (userSession.checkAuthorization(false, ROLE_ADMINISTRATOR, ROLE_READONLY)) {
            url = ViewSerialObjectDialog.PAGE_INIT_URL + selItemOfSerialObjects.getId();
        }

        return url;
    }

    /**
     * Initialize view
     */
    @Generated
    public void initView() {
        logger.debug("Initialize grid panel");

        bundle = ResourceBundle.getBundle(DEFAULT_BUNDLE_NAME, userSession.getLocale());

        fetchSerialObjects();

        logger.debug("Grid panel initialization finished");
    }

    /**
     * Fetch data for grid panel
     */
    @Generated
    public void fetchSerialObjects() {
        // Get data from server
        try {
            serialObjectsList = new ArrayList<>(serialNumberSetService.getSerialObjectsOfSerialNumberSet(selectedObjectId));
        }
        catch (final Exception e) {
            logger.error("Error while fetching grid panel data for object with id '{}'!", selectedObjectId, e);

            MessageUtil.sendFacesMessage(bundle, FacesMessage.SEVERITY_ERROR, DIALOG_INIT_FAIL, e);
        }
    }

}
