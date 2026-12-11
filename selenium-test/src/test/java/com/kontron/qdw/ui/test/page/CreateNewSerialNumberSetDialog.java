package com.kontron.qdw.ui.test.page;

import net.sourceforge.jbizmo.commons.selenium.junit.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import net.sourceforge.jbizmo.commons.selenium.page.imp.primefaces.*;

public class CreateNewSerialNumberSetDialog extends AbstractPageObject {
    @Generated
    public static final String RESOURCE_PATH = "/dialog/CreateNewSerialNumberSetDialog.jsf";
    @Generated
    public static final String FIELD_ID_TXTCODE = "form:txtCode";
    @Generated
    public static final String FIELD_ID_TXTSHORTTEXT = "form:txtShortText";
    @Generated
    public static final String FIELD_ID_TXTCOMMENT = "form:txtComment";
    @Generated
    public static final String FIELD_ID_LISTSERIALOBJECTS = "form:listSerialObjects";
    @Generated
    private final DualDataListComponent listSerialObjects;

    /**
     * Constructor
     * @param testContext
     */
    @Generated
    public CreateNewSerialNumberSetDialog(SeleniumTestContext testContext) {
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