package com.kontron.qdw.dto.material;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;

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
    public static final String ATTR_SERIALNUMBERS = "serialNumbers";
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
    private Collection<String> serialNumbers = new ArrayList<>();

    @Generated
    public SerialNumberSetUpdateDTO() {
    }

    @Generated
    public SerialNumberSetUpdateDTO(String code) {
        this.code = code;
    }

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



    @Generated
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (getClass() != obj.getClass()) {
            return false;
        }

        final var dto = (SerialNumberSetUpdateDTO) obj;

        if (this.code == null) {
            if (dto.getCode() != null) {
                return false;
            }
        }
        else if (!this.code.equals(dto.getCode())) {
            return false;
        }

        return true;
    }

    @Generated
    @Override
    public int hashCode() {
        return (code == null) ? 0 : code.hashCode();
    }



    @Generated
    public String getCode() {
        return this.code;
    }

    @Generated
    public void setCode(String code) {
        this.code = code;
    }

    @Generated
    public String getShortText() {
        return this.shortText;
    }

    @Generated
    public void setShortText(String shortText) {
        this.shortText = shortText;
    }

    @Generated
    public String getComment() {
        return this.comment;
    }

    @Generated
    public void setComment(String comment) {
        this.comment = comment;
    }

    @Generated
    public LocalDateTime getCreationDate() {
        return this.creationDate;
    }

    @Generated
    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    @Generated
    public LocalDateTime getLastUpdate() {
        return this.lastUpdate;
    }

    @Generated
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Generated
    public int getVersion() {
        return this.version;
    }

    @Generated
    public void setVersion(int version) {
        this.version = version;
    }

    public Collection<String> getSerialNumbers() {
        return serialNumbers;
    }

    public void setSerialNumbers(Collection<String> serialNumbers) {
        this.serialNumbers = serialNumbers;
    }

}
