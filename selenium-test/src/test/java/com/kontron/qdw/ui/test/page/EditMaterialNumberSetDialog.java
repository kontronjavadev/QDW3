package com.kontron.qdw.ui.test.page;

import net.sourceforge.jbizmo.commons.selenium.page.imp.primefaces.*;
import net.sourceforge.jbizmo.commons.selenium.junit.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

public class EditMaterialNumberSetDialog extends AbstractPageObject {
    @Generated
    public static final String RESOURCE_PATH = "/dialog/EditMaterialNumberSetDialog.jsf";
    @Generated
    public static final String FIELD_ID_TXTLABEL = "form:tabview1:txtLabel";
    @Generated
    public static final String FIELD_ID_TXTID = "form:tabview1:txtId";
    @Generated
    public static final String FIELD_ID_TXTVERSION = "form:tabview1:txtVersion";
    @Generated
    public static final String FIELD_ID_TXTCREATIONDATE = "form:tabview1:txtCreationDate";
    @Generated
    public static final String FIELD_ID_TXTLASTUPDATE = "form:tabview1:txtLastUpdate";
    @Generated
    public static final String FIELD_ID_LISTMATERIALS = "form:listMaterials";
    @Generated
    public static final String TAB_PAGE_PANADMINISTRATION = "form:tabview1:tabPanAdministration";
    @Generated
    public static final String TAB_PAGE_PANMATERIALNUMBERSET = "form:tabview1:tabPanMaterialNumberSet";
    @Generated
    private final DualDataListComponent listMaterials;

    /**
     * Constructor
     * @param testContext
     */
    @Generated
    public EditMaterialNumberSetDialog(SeleniumTestContext testContext) {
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