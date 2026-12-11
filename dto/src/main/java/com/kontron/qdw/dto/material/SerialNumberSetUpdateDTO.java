package com.kontron.qdw.dto.material;

import java.util.*;
import java.io.Serializable;
import com.kontron.qdw.dto.serial.*;
import java.time.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

public class SerialNumberSetUpdateDTO implements Serializable {
    @Generated
    private static final long serialVersionUID = 1L;
    @Generated
    public static final String ATTR_CODE = "code";
    @Generated
    public static final String ATTR_SHORTTEXT = "shortText";
    @Generated
    public static final String ATTR_COMMENT = "comment";
    @Generated
    public static final String ATTR_CREATIONDATE = "creationDate";
    @Generated
    public static final String ATTR_LASTUPDATE = "lastUpdate";
    @Generated
    public static final String ATTR_VERSION = "version";
    @Generated
    public static final String ATTR_SERIALOBJECTS = "serialObjects";
    @Generated
    private String code;
    @Generated
    private String shortText;
    @Generated
    private String comment;
    @Generated
    private LocalDateTime creationDate;
    @Generated
    private LocalDateTime lastUpdate;
    @Generated
    private int version;
    @Generated
    private Collection<SerialObjectListDTO> serialObjects = new ArrayList<>();

    /**
     * Default constructor
     */
    @Generated
    public SerialNumberSetUpdateDTO() {
    }

    /**
     * Constructor with ID attribute
     * @param code
     */
    @Generated
    public SerialNumberSetUpdateDTO(String code) {
        this.code = code;
    }

    /**
     * Constructor using fields
     * @param code
     * @param shortText
     * @param comment
     * @param creationDate
     * @param lastUpdate
     * @param version
     */
    @Generated
    public SerialNumberSetUpdateDTO(String code, String shortText, String comment, LocalDateTime creationDate, LocalDateTime lastUpdate,
            int version) {
        this.code = code;
        this.shortText = shortText;
        this.comment = comment;
        this.creationDate = creationDate;
        this.lastUpdate = lastUpdate;
        this.version = version;
    }

    /**
     * @return the code
     */
    @Generated
    public String getCode() {
        return this.code;
    }

    /**
     * @param code the code to set
     */
    @Generated
    public void setCode(String code) {
        this.code = code;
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
     * @return the comment
     */
    @Generated
    public String getComment() {
        return this.comment;
    }

    /**
     * @param comment the comment to set
     */
    @Generated
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * @return the creation date
     */
    @Generated
    public LocalDateTime getCreationDate() {
        return this.creationDate;
    }

    /**
     * @param creationDate the creation date to set
     */
    @Generated
    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * @return the last update
     */
    @Generated
    public LocalDateTime getLastUpdate() {
        return this.lastUpdate;
    }

    /**
     * @param lastUpdate the last update to set
     */
    @Generated
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    /**
     * @return the version
     */
    @Generated
    public int getVersion() {
        return this.version;
    }

    /**
     * @param version the version to set
     */
    @Generated
    public void setVersion(int version) {
        this.version = version;
    }

    /**
     * @return a collection of serial objects
     */
    @Generated
    public Collection<SerialObjectListDTO> getSerialObjects() {
        return this.serialObjects;
    }

    /**
     * @param serialObjects the serial objects to set
     */
    @Generated
    public void setSerialObjects(Collection<SerialObjectListDTO> serialObjects) {
        this.serialObjects = serialObjects;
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

        final var dto = (SerialNumberSetUpdateDTO) obj;

        if (this.code == null) {
            if (dto.getCode() != null)
                return false;
        }
        else if (!this.code.equals(dto.getCode()))
            return false;

        return true;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Generated
    @Override
    public int hashCode() {
        return (code == null) ? 0 : code.hashCode();
    }

}