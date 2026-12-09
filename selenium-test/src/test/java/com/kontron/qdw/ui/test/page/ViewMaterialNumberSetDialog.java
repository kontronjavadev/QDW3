package com.kontron.qdw.ui.test.page;

import net.sourceforge.jbizmo.commons.selenium.page.imp.primefaces.*;
import net.sourceforge.jbizmo.commons.selenium.junit.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

public class ViewMaterialNumberSetDialog extends AbstractPageObject {
    @Generated
    public static final String RESOURCE_PATH = "/dialog/ViewMaterialNumberSetDialog.jsf";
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
    public static final String TAB_PAGE_PANADMINISTRATION = "form:tabview1:tabPanAdministration";
    @Generated
    public static final String TAB_PAGE_PANMATERIALNUMBERSET = "form:tabview1:tabPanMaterialNumberSet";
    @Generated
    private final MaterialNumberSetMaterialsPanel gridPanelMaterials;

    /**
     * Constructor
     * @param testContext
     */
    @Generated
    public ViewMaterialNumberSetDialog(SeleniumTestContext testContext) {
        super(testContext);

        gridPanelMaterials = new MaterialNumberSetMaterialsPanel(testContext, "form:gridMaterialNumberSetMaterialsPanel");
    }

    /**
     * @return the grid panel that contains all materials of this material number set
     */
    @Generated
    public MaterialNumberSetMaterialsPanel getGridPanelMaterials() {
        return gridPanelMaterials;
    }

}