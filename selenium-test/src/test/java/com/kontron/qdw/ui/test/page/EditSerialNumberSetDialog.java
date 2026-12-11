package com.kontron.qdw.ui.test.page;

import net.sourceforge.jbizmo.commons.selenium.junit.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import net.sourceforge.jbizmo.commons.selenium.page.imp.primefaces.*;

public class EditSerialNumberSetDialog extends AbstractPageObject {
    @Generated
    public static final String RESOURCE_PATH = "/dialog/EditSerialNumberSetDialog.jsf";
    @Generated
    public static final String FIELD_ID_TXTCODE = "form:tabview1:txtCode";
    @Generated
    public static final String FIELD_ID_TXTSHORTTEXT = "form:tabview1:txtShortText";
    @Generated
    public static final String FIELD_ID_TXTCOMMENT = "form:tabview1:txtComment";
    @Generated
    public static final String FIELD_ID_TXTCREATIONDATE = "form:tabview1:txtCreationDate";
    @Generated
    public static final String FIELD_ID_TXTLASTUPDATE = "form:tabview1:txtLastUpdate";
    @Generated
    public static final String FIELD_ID_TXTVERSION = "form:tabview1:txtVersion";
    @Generated
    public static final String FIELD_ID_LISTSERIALOBJECTS = "form:listSerialObjects";
    @Generated
    public static final String TAB_PAGE_PANADMINISTRATION = "form:tabview1:tabPanAdministration";
    @Generated
    public static final String TAB_PAGE_PANSERIALNUMBERSET = "form:tabview1:tabPanSerialNumberSet";
    @Generated
    private final DualDataListComponent listSerialObjects;

    /**
     * Constructor
     * @param testContext
     */
    @Generated
    public EditSerialNumberSetDialog(SeleniumTestContext testContext) {
        super(testContext);

        listSerialObjects = new DualDataListComponent(this, FIELD_ID_LISTSERIALOBJECTS, true);
    }

    /**
     * @return the serial object selection list field
     */
    @Generated
    public DualDataListComponent getListSerialObjects() {
        return listSerialObjects;
    }

}