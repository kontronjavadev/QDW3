package com.kontron.qdw.domain.material;

import com.kontron.qdw.domain.serial.*;
import jakarta.persistence.*;
import java.util.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import com.kontron.qdw.domain.base.*;

@Entity
@Table(name = "serial_number_set_tab")
@NamedQuery(name = SerialNumberSet.NQ_GET_SERIALOBJECTS, query = "select b from SerialNumberSet a join a.serialObjects b where a.code = :code")
@NamedQuery(name = SerialNumberSet.NQ_DELETE_ALL, query = "delete from SerialNumberSet a")
@NamedQuery(name = SerialNumberSet.NQ_DELETE, query = "delete from SerialNumberSet a where a.code = :code")
@NamedQuery(name = SerialNumberSet.NQ_GET_ALL, query = "select a from SerialNumberSet a")
@NamedQuery(name = SerialNumberSet.NQ_FIND, query = "select a from SerialNumberSet a where a.code = :code")
@NamedQuery(name = SerialNumberSet.NQ_CHECK, query = "select count(a) from SerialNumberSet a where a.code = :code")
@NamedQuery(name = SerialNumberSet.NQ_COUNT, query = "select count(a) from SerialNumberSet a")
public class SerialNumberSet extends AbstractFuntionalEntity {
    @Generated
    public static final String NQ_DELETE_ALL = "SerialNumberSet.deleteAll";
    @Generated
    public static final String NQ_COUNT = "SerialNumberSet.count";
    @Generated
    public static final String NQ_DELETE = "SerialNumberSet.delete";
    @Generated
    public static final String NQ_GET_SERIALOBJECTS = "SerialNumberSet.getSerialObjects";
    @Generated
    public static final String NQ_GET_ALL = "SerialNumberSet.getAll";
    @Generated
    public static final String NQ_CHECK = "SerialNumberSet.check";
    @Generated
    public static final String NQ_FIND = "SerialNumberSet.find";
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "serial_number_set_item_tab", joinColumns = { @JoinColumn(name = "serial_number_set") }, inverseJoinColumns = {
            @JoinColumn(name = "serial_number") })
    @Generated
    private Collection<SerialObject> serialObjects = new ArrayList<>();

    /**
     * Default constructor
     */
    @Generated
    public SerialNumberSet() {
    }

    /**
     * Constructor using primary key field
     * @param code
     */
    @Generated
    public SerialNumberSet(String code) {
        super(code);
    }

    /**
     * @return a collection of serial objects
     */
    @Generated
    public Collection<SerialObject> getSerialObjects() {
        return this.serialObjects;
    }

    /**
     * @param serialObjects the serial objects to set
     */
    @Generated
    public void setSerialObjects(Collection<SerialObject> serialObjects) {
        this.serialObjects = serialObjects;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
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

        final var bean = (SerialNumberSet) obj;

        if (getCode() == null) {
            if (bean.getCode() != null) {
                return false;
            }
        }
        else if (!getCode().equals(bean.getCode())) {
            return false;
        }

        return true;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Generated
    @Override
    public int hashCode() {
        // Return hash code of current date if primary key field is not yet set!
        if (getCode() == null) {
            return new java.util.Date().hashCode();
        }

        return getCode().hashCode();
    }

}
