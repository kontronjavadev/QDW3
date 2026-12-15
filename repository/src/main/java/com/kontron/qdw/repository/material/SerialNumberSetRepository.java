package com.kontron.qdw.repository.material;

import net.sourceforge.jbizmo.commons.random.*;
import com.kontron.qdw.domain.material.*;
import net.sourceforge.jbizmo.commons.jpa.*;
import jakarta.ejb.*;
import jakarta.validation.*;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class SerialNumberSetRepository extends AbstractRepository<SerialNumberSet, String> {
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

}