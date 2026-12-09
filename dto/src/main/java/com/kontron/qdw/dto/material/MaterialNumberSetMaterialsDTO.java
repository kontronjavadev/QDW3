package com.kontron.qdw.dto.material;

import java.io.Serializable;
import net.sourceforge.jbizmo.commons.annotation.Generated;

public class MaterialNumberSetMaterialsDTO implements Serializable {
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    public static final String ATTR_MATERIALNUMBER = "materialNumber";
    @Generated
    public static final String ATTR_SAPNUMBER = "sapNumber";
    @Generated
    public static final String ATTR_SHORTTEXT = "shortText";
    @Generated
    public static final String ATTR_MATERIALHIERARCHY = "materialHierarchy";
    @Generated
    public static final String ATTR_ID = "id";
    @Generated
    public static final String ATTR_OWNERLOCATIONCODE = "ownerLocationCode";
    @Generated
    public static final String ATTR_MATERIALCLASSCODE = "materialClassCode";
    @Generated
    public static final String ATTR_MATERIALTYPECODE = "materialTypeCode";
    @Generated
    public static final String SELECT_MATERIALNUMBER = "a.materialNumber";
    @Generated
    public static final String SELECT_SAPNUMBER = "a.sapNumber";
    @Generated
    public static final String SELECT_SHORTTEXT = "a.shortText";
    @Generated
    public static final String SELECT_MATERIALHIERARCHY = "a.materialHierarchy";
    @Generated
    public static final String SELECT_ID = "a.id";
    @Generated
    public static final String SELECT_OWNERLOCATIONCODE = "b.code";
    @Generated
    public static final String SELECT_MATERIALCLASSCODE = "c.code";
    @Generated
    public static final String SELECT_MATERIALTYPECODE = "d.code";
    @Generated
    private String materialNumber;
    @Generated
    private String sapNumber;
    @Generated
    private String shortText;
    @Generated
    private String materialHierarchy;
    @Generated
    private long id;
    @Generated
    private String ownerLocationCode;
    @Generated
    private String materialClassCode;
    @Generated
    private String materialTypeCode;

    /**
     * Default constructor
     */
    @Generated
    public MaterialNumberSetMaterialsDTO() {
    }

    /**
     * Constructor with ID attribute
     * @param id
     */
    @Generated
    public MaterialNumberSetMaterialsDTO(long id) {
        this.id = id;
    }

    /**
     * Constructor with ID and display attribute
     * @param materialNumber
     * @param id
     */
    @Generated
    public MaterialNumberSetMaterialsDTO(String materialNumber, long id) {
        this.materialNumber = materialNumber;
        this.id = id;
    }

    /**
     * Constructor using fields
     * @param materialNumber
     * @param sapNumber
     * @param shortText
     * @param materialHierarchy
     * @param id
     * @param ownerLocationCode
     * @param materialClassCode
     * @param materialTypeCode
     */
    @Generated
    public MaterialNumberSetMaterialsDTO(String materialNumber, String sapNumber, String shortText, String materialHierarchy, long id,
            String ownerLocationCode, String materialClassCode, String materialTypeCode) {
        this.materialNumber = materialNumber;
        this.sapNumber = sapNumber;
        this.shortText = shortText;
        this.materialHierarchy = materialHierarchy;
        this.id = id;
        this.ownerLocationCode = ownerLocationCode;
        this.materialClassCode = materialClassCode;
        this.materialTypeCode = materialTypeCode;
    }

    /**
     * @return the material number
     */
    @Generated
    public String getMaterialNumber() {
        return this.materialNumber;
    }

    /**
     * @param materialNumber the material number to set
     */
    @Generated
    public void setMaterialNumber(String materialNumber) {
        this.materialNumber = materialNumber;
    }

    /**
     * @return the sap number
     */
    @Generated
    public String getSapNumber() {
        return this.sapNumber;
    }

    /**
     * @param sapNumber the sap number to set
     */
    @Generated
    public void setSapNumber(String sapNumber) {
        this.sapNumber = sapNumber;
    }

    /**
     * @return the short text
     */
    @Generated
    public String getShortText() {
        return this.shortText;
    }

    /**
     * @param shortText the short text to set
     */
    @Generated
    public void setShortText(String shortText) {
        this.shortText = shortText;
    }

    /**
     * @return the material hierarchy
     */
    @Generated
    public String getMaterialHierarchy() {
        return this.materialHierarchy;
    }

    /**
     * @param materialHierarchy the material hierarchy to set
     */
    @Generated
    public void setMaterialHierarchy(String materialHierarchy) {
        this.materialHierarchy = materialHierarchy;
    }

    /**
     * @return the id
     */
    @Generated
    public long getId() {
        return this.id;
    }

    /**
     * @param id the id to set
     */
    @Generated
    public void setId(long id) {
        this.id = id;
    }

    /**
     * @return the code of the location
     */
    @Generated
    public String getOwnerLocationCode() {
        return this.ownerLocationCode;
    }

    /**
     * @param ownerLocationCode the code of the location to set
     */
    @Generated
    public void setOwnerLocationCode(String ownerLocationCode) {
        this.ownerLocationCode = ownerLocationCode;
    }

    /**
     * @return the code of the material class
     */
    @Generated
    public String getMaterialClassCode() {
        return this.materialClassCode;
    }

    /**
     * @param materialClassCode the code of the material class to set
     */
    @Generated
    public void setMaterialClassCode(String materialClassCode) {
        this.materialClassCode = materialClassCode;
    }

    /**
     * @return the code of the material type
     */
    @Generated
    public String getMaterialTypeCode() {
        return this.materialTypeCode;
    }

    /**
     * @param materialTypeCode the code of the material type to set
     */
    @Generated
    public void setMaterialTypeCode(String materialTypeCode) {
        this.materialTypeCode = materialTypeCode;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Generated
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        final var dto = (MaterialNumberSetMaterialsDTO) obj;

        return this.id == dto.getId() && this.materialNumber.equals(dto.getMaterialNumber());
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Generated
    @Override
    public int hashCode() {
        return (int) (id ^ (id >>> 32));
    }

}