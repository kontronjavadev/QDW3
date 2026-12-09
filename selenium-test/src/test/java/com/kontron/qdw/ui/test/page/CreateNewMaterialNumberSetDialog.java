package com.kontron.qdw.ui.test.page;

import net.sourceforge.jbizmo.commons.selenium.page.imp.primefaces.*;
import net.sourceforge.jbizmo.commons.selenium.junit.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

public class CreateNewMaterialNumberSetDialog extends AbstractPageObject {
    @Generated
    public static final String RESOURCE_PATH = "/dialog/CreateNewMaterialNumberSetDialog.jsf";
    @Generated
    public static final String FIELD_ID_TXTLABEL = "form:txtLabel";
    @Generated
    public static final String FIELD_ID_LISTMATERIALS = "form:listMaterials";
    @Generated
    private final DualDataListComponent listMaterials;

    /**
     * Constructor
     * @param testContext
     */
    @Generated
    public CreateNewMaterialNumberSetDialog(SeleniumTestContext testContext) {
        super(testContext);

        listMaterials = new DualDataListComponent(this, FIELD_ID_LISTMATERIALS, true);
    }

    /**
     * @return the material selection list field
     */
    @Generated
    public DualDataListComponent getListMaterials() {
        return listMaterials;
    }

}