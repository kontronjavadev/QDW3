package com.kontron.qdw.boundary.material;

import com.kontron.qdw.domain.material.*;
import net.sourceforge.jbizmo.commons.search.exception.*;
import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.MAX_LIST_SIZE;
import java.util.*;
import jakarta.validation.ConstraintViolationException;
import com.kontron.qdw.repository.material.*;
import com.kontron.qdw.dto.serial.*;
import com.kontron.qdw.dto.material.*;
import jakarta.inject.*;
import jakarta.ejb.*;
import jakarta.annotation.security.*;
import net.sourceforge.jbizmo.commons.search.dto.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class SerialNumberSetBoundaryService {
    @Generated
    private final SerialNumberSetRepository repository;

    /**
     * Default constructor
     */
    @Generated
    public SerialNumberSetBoundaryService() {
        this.repository = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param repository
     */
    @Inject
    @Generated
    public SerialNumberSetBoundaryService(SerialNumberSetRepository repository) {
        this.repository = repository;
    }

    /**
     * @param code
     * @return the serial number set object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialNumberSetDTO findById(String code) {
        // Find persistent object
        final SerialNumberSet serialNumberSet = repository.findById(code, true);

        final var dto = new SerialNumberSetDTO();
        dto.setCode(serialNumberSet.getCode());
        dto.setShortText(serialNumberSet.getShortText());

        return dto;
    }

    /**
     * @return a list of serial number sets objects
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialNumberSetDTO> findAll() {
        final var resultList = new ArrayList<SerialNumberSetDTO>();

        for (final SerialNumberSet serialNumberSet : repository.findAll()) {
            final var dto = new SerialNumberSetDTO();
            dto.setCode(serialNumberSet.getCode());
            dto.setShortText(serialNumberSet.getShortText());

            resultList.add(dto);
        }

        return resultList;
    }

    /**
     * Search for serial number set objects
     * @param searchObj a generic container that holds filter criteria
     * @return a list of serial number set objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialNumberSetSearchDTO> searchAllSerialNumberSets(SearchDTO searchObj) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialNumberSetSearchDTO.SELECT_CODE);
        selectTokens.add(SerialNumberSetSearchDTO.SELECT_SHORTTEXT);
        selectTokens.add(SerialNumberSetSearchDTO.SELECT_COMMENT);
        selectTokens.add(SerialNumberSetSearchDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialNumberSetSearchDTO.SELECT_LASTUPDATE);

        searchObj.setFromClause("from SerialNumberSet a order by a.code");

        return repository.search(searchObj, SerialNumberSetSearchDTO.class, selectTokens);
    }

    /**
     * Count serial number set objects
     * @param searchObj the query criteria
     * @return the number of objects a query would return
     * @throws GeneralSearchException if the count operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public long countAllSerialNumberSets(SearchDTO searchObj) {
        searchObj.setFromClause("from SerialNumberSet a order by a.code");

        return repository.count(searchObj);
    }

    /**
     * Delete existing serial number set
     * @param code the ID of the object to be deleted
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void deleteSerialNumberSet(String code) {
        repository.delete(code);
    }

    /**
     * Create copy of selected serial number set
     * @param sourceObjectId
     * @param loggedOnUserId
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     * @return the id of the new object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public String copy(String sourceObjectId, long loggedOnUserId) {
        final SerialNumberSet sourceObject = repository.findById(sourceObjectId);
        final SerialNumberSet targetObject = repository.copy(sourceObject, null, loggedOnUserId);

        return targetObject.getCode();
    }

    /**
     * Get all serial objects of a given serial number set
     * @param id
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialNumberSetSerialObjectsDTO> getSerialObjectsOfSerialNumberSet(String id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_SERIALNUMBER);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_ASSEMBLYDATE);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_CUSTOMERSERIALNUMBER);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_PRODUCTIONORDERNUMBER);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_ID);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_MATERIALMATERIALNUMBER);
        selectTokens.add(SerialNumberSetSerialObjectsDTO.SELECT_MATERIALID);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(MAX_LIST_SIZE);
        searchObj.setFromClause("from SerialNumberSet x join x.serialObjects a join a.material b");

        final var parentFilterField = searchObj.addSearchField("x.code", SearchFieldDataTypeEnum.STRING);
        parentFilterField.setFilterCriteria(id);

        return repository.search(searchObj, SerialNumberSetSerialObjectsDTO.class, selectTokens);
    }

}
