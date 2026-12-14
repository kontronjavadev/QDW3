package com.kontron.qdw.boundary.material;

import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.MAX_LIST_SIZE;

import java.util.ArrayList;
import java.util.List;

import com.kontron.qdw.domain.material.SerialNumberSet;
import com.kontron.qdw.dto.material.*;
import com.kontron.qdw.dto.serial.SerialNumberSetSerialObjectsDTO;
import com.kontron.qdw.repository.material.SerialNumberSetRepository;

import jakarta.annotation.security.PermitAll;
import jakarta.ejb.*;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolationException;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;
import net.sourceforge.jbizmo.commons.search.dto.*;
import net.sourceforge.jbizmo.commons.search.exception.GeneralSearchException;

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
     * Create new serial number set
     * @param object
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     * @return the persisted serial number set object
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialNumberSetCreateDTO createSerialNumberSet(SerialNumberSetCreateDTO object) {
        // Create new object to be persisted
        var newSerialNumberSet = new SerialNumberSet();
        newSerialNumberSet.setCode(object.getCode() != null ? object.getCode().trim() : null);
        newSerialNumberSet.setShortText(object.getShortText() != null ? object.getShortText().trim() : null);
        newSerialNumberSet.setComment(object.getComment() != null ? object.getComment().trim() : null);
        newSerialNumberSet.setSerialNumbers(new ArrayList<>(object.getSerialNumbers()));


        newSerialNumberSet = repository.persist(newSerialNumberSet, true, true);

        object.setCreationDate(newSerialNumberSet.getCreationDate());
        object.setVersion(newSerialNumberSet.getVersion());

        return object;
    }

    /**
     * Update existing serial number set object
     * @param object the serial number set to update
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void updateSerialNumberSet(SerialNumberSetUpdateDTO object) {
        // Find and attach object
        SerialNumberSet serialNumberSet = repository.findById(object.getCode(), true);

        serialNumberSet.setShortText(object.getShortText() != null ? object.getShortText().trim() : null);
        serialNumberSet.setComment(object.getComment() != null ? object.getComment().trim() : null);
        serialNumberSet.setVersion(object.getVersion());
        serialNumberSet.setSerialNumbers(new ArrayList<>(object.getSerialNumbers()));


        repository.merge(serialNumberSet, false);
    }

    /**
     * Find serial number set by its ID
     * @param code
     * @return the serial number set object
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialNumberSetUpdateDTO getSerialNumberSetForUpdate(String code) {
        // Find persistent object
        final SerialNumberSet serialNumberSet = repository.findById(code, true);

        final SerialNumberSetUpdateDTO dto = new SerialNumberSetUpdateDTO();
        dto.setCode(serialNumberSet.getCode());
        dto.setShortText(serialNumberSet.getShortText());
        dto.setComment(serialNumberSet.getComment());
        dto.setCreationDate(serialNumberSet.getCreationDate());
        dto.setLastUpdate(serialNumberSet.getLastUpdate());
        dto.setVersion(serialNumberSet.getVersion());

        dto.setSerialNumbers(new ArrayList<>(serialNumberSet.getSerialNumbers()));

        return dto;
    }

    /**
     * Get all serial objects of a given serial number set
     * @param id
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Customized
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
        searchObj.setFromClause("from SerialNumberSet x "
                + "join x.serialNumbers sn "
                + "join SerialObject a on a.serialNumber = sn "
                + "join a.material b ");

        final var parentFilterField = searchObj.addSearchField("x.code", SearchFieldDataTypeEnum.STRING);
        parentFilterField.setFilterCriteria(id);

        final SearchFieldDTO orderField1 = searchObj.addSearchField(
                SerialNumberSetSerialObjectsDTO.SELECT_MATERIALMATERIALNUMBER, SearchFieldDataTypeEnum.STRING);
        orderField1.setSortIndex(1);
        orderField1.setSortOrder(SortDirectionEnum.ASC);

        final SearchFieldDTO orderField2 = searchObj.addSearchField(
                SerialNumberSetSerialObjectsDTO.SELECT_SERIALNUMBER, SearchFieldDataTypeEnum.STRING);
        orderField2.setSortIndex(2);
        orderField2.setSortOrder(SortDirectionEnum.ASC);


        return repository.search(searchObj, SerialNumberSetSerialObjectsDTO.class, selectTokens);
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
     * Find serial number set by its ID
     * @param code
     * @return the serial number set object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialNumberSetViewDTO findSerialNumberSetById(String code) {
        // Find persistent object
        final SerialNumberSet serialNumberSet = repository.findById(code, true);

        final var dto = new SerialNumberSetViewDTO();
        dto.setCode(serialNumberSet.getCode());
        dto.setShortText(serialNumberSet.getShortText());
        dto.setComment(serialNumberSet.getComment());
        dto.setCreationDate(serialNumberSet.getCreationDate());
        dto.setLastUpdate(serialNumberSet.getLastUpdate());
        dto.setVersion(serialNumberSet.getVersion());

        return dto;
    }

}
