package com.kontron.qdw.repository.material;

import com.kontron.qdw.domain.serial.*;
import net.sourceforge.jbizmo.commons.random.*;
import java.util.*;
import com.kontron.qdw.domain.material.*;
import net.sourceforge.jbizmo.commons.jpa.*;
import jakarta.persistence.*;
import jakarta.ejb.*;
import jakarta.validation.*;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class SerialNumberSetRepository extends AbstractRepository<SerialNumberSet, String> {
    @Generated
    private static final String PARAM_CODE = "code";

    /**
     * Create a deep copy of the given serial number set
     * @param sourceObject
     * @param targetObject
     * @param loggedOnUserId
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     * @return the new serial number set
     */
    @Customized
    public SerialNumberSet copy(SerialNumberSet sourceObject, SerialNumberSet targetObject, long loggedOnUserId) {
        if (targetObject == null) {
            targetObject = new SerialNumberSet();
        }

        targetObject.setCode(RandomStringGenerator.generateRandomString(50));
        targetObject.setShortText(sourceObject.getShortText());
        targetObject.setComment(sourceObject.getComment());
        targetObject.setSerialNumbers(sourceObject.getSerialNumbers());

        targetObject = persist(targetObject, false, false);

        return targetObject;
    }

    /**
     * Find a persistent serial number set by using the primary key of the provided object
     * @param serialNumberSet
     * @return the serial number set or null if the object could not be found
     */
    @Generated
    public SerialNumberSet findById(SerialNumberSet serialNumberSet) {
        return findById(serialNumberSet.getCode());
    }

    /**
     * Get all serial objects of this serial number set
     * @param code
     * @return a list of serial objects of this serial number set
     */
    @Generated
    public List<SerialObject> getSerialObjects(String code) {
        final TypedQuery<SerialObject> query = em.createNamedQuery(SerialNumberSet.NQ_GET_SERIALOBJECTS, SerialObject.class);
        query.setParameter(PARAM_CODE, code);

        return query.getResultList();
    }

}
