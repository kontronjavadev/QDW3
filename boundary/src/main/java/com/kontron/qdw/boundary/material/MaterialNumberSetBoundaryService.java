package com.kontron.qdw.boundary.material;

import com.kontron.qdw.domain.material.*;
import net.sourceforge.jbizmo.commons.search.exception.*;
import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.DEFAULT_LIST_SIZE;
import java.util.*;
import java.util.stream.Collectors;

import jakarta.validation.ConstraintViolationException;
import com.kontron.qdw.repository.material.*;
import com.kontron.qdw.dto.material.*;
import jakarta.inject.*;
import jakarta.ejb.*;
import jakarta.annotation.security.*;
import net.sourceforge.jbizmo.commons.search.dto.*;
import net.sourceforge.jbizmo.commons.repository.*;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class MaterialNumberSetBoundaryService {
    @Generated
    private final MaterialNumberSetRepository repository;
    private final MaterialRepository materialRepository;

    /**
     * Default constructor
     */
    @Generated
    public MaterialNumberSetBoundaryService() {
        repository = null;
        materialRepository = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param repository
     */
    @Inject
    @Generated
    public MaterialNumberSetBoundaryService(MaterialNumberSetRepository repository, MaterialRepository materialRepository) {
        this.repository = repository;
        this.materialRepository = materialRepository;
    }



    /**
     * Update existing material number set object
     * @param matNrSetNeu the material number set to update
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void updateMaterialNumberSet(MaterialNumberSetUpdateDTO matNrSetNeu) {
        // Find and attach matNrSetNeu
        MaterialNumberSet matNrSetExist = repository.findById(matNrSetNeu.getId(), true);

        matNrSetExist.setLabel(matNrSetNeu.getLabel() != null ? matNrSetNeu.getLabel().trim() : null);
        matNrSetExist.setVersion(matNrSetNeu.getVersion());

        // long start = System.currentTimeMillis();
        // List<Material> materials = materialRepository.findByIds(matNrSetNeu.getMaterials().stream().map(MaterialListDTO::getId).toList(), false);
        // matNrSetExist.setMaterials(materials);
        // long end = System.currentTimeMillis();
        // System.out.println("Material holen: " + (end - start) + " ms");


        // matNrSetExist hat alle Materialien attached, matNrSetNeu hingegen detached, also abgleichen, um nur die nötigen nachzuladen
        Set<Long> sollStand = matNrSetNeu.getMaterials().stream().map(MaterialListDTO::getId).collect(Collectors.toSet());

        // nicht länger vorhandene Materialien aus dem matNrSetExist entfernen
        matNrSetExist.getMaterials().removeIf(mat -> !sollStand.contains(mat.getId()));
        // bisherige Materialien des matNrSetExist entfernen, um nur die hinzugekommenen nachzuladen
        sollStand.removeAll(matNrSetExist.getMaterials().stream().map(Material::getId).toList());

        List<Material> hinzugekommeneMat = materialRepository.findByIds(sollStand, false);
        matNrSetExist.getMaterials().addAll(hinzugekommeneMat);


        repository.merge(matNrSetExist, true, true);
    }

    /**
     * Create new material number set
     * @param object
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     * @return the persisted material number set object
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public MaterialNumberSetCreateDTO createMaterialNumberSet(MaterialNumberSetCreateDTO object) {
        // Create new object to be persisted
        MaterialNumberSet newMaterialNumberSet = new MaterialNumberSet();
        newMaterialNumberSet.setLabel(object.getLabel() != null ? object.getLabel().trim() : null);

        Set<Long> matIds = object.getMaterials().stream().map(MaterialListDTO::getId).collect(Collectors.toSet());
        List<Material> mats = materialRepository.findByIds(matIds, false);
        newMaterialNumberSet.setMaterials(mats);


        // newMaterialNumberSet.setMaterials(new ArrayList<>());
        // for (final MaterialListDTO a : object.getMaterials()) {
        // final Material b = repository.getReference(Material.class, a.getId());
        // newMaterialNumberSet.getMaterials().add(b);
        // }


        newMaterialNumberSet = repository.persist(newMaterialNumberSet, true, true, true);

        object.setId(newMaterialNumberSet.getId());
        object.setVersion(newMaterialNumberSet.getVersion());
        object.setCreationDate(newMaterialNumberSet.getCreationDate());

        return object;
    }



    /**
     * @return a list of material number sets objects
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<MaterialNumberSetDTO> findAll() {
        final var resultList = new ArrayList<MaterialNumberSetDTO>();

        for (final MaterialNumberSet materialNumberSet : repository.findAll()) {
            final var dto = new MaterialNumberSetDTO();
            dto.setId(materialNumberSet.getId());
            dto.setLabel(materialNumberSet.getLabel());

            resultList.add(dto);
        }

        return resultList;
    }

    /**
     * @param id
     * @return the material number set object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public MaterialNumberSetDTO findById(long id) {
        // Find persistent object
        final MaterialNumberSet materialNumberSet = repository.findById(id, true);

        final var dto = new MaterialNumberSetDTO();
        dto.setId(materialNumberSet.getId());
        dto.setLabel(materialNumberSet.getLabel());

        return dto;
    }

    /**
     * Search for material number set objects
     * @param searchObj a generic container that holds filter criteria
     * @return a list of material number set objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<MaterialNumberSetSearchDTO> searchAllMaterialNumberSets(SearchDTO searchObj) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(MaterialNumberSetSearchDTO.SELECT_LABEL);
        selectTokens.add(MaterialNumberSetSearchDTO.SELECT_ID);
        selectTokens.add(MaterialNumberSetSearchDTO.SELECT_CREATIONDATE);
        selectTokens.add(MaterialNumberSetSearchDTO.SELECT_LASTUPDATE);

        searchObj.setFromClause("from MaterialNumberSet a order by a.label");

        return repository.search(searchObj, MaterialNumberSetSearchDTO.class, selectTokens);
    }

    /**
     * Count material number set objects
     * @param searchObj the query criteria
     * @return the number of objects a query would return
     * @throws GeneralSearchException if the count operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public long countAllMaterialNumberSets(SearchDTO searchObj) {
        searchObj.setFromClause("from MaterialNumberSet a order by a.label");

        return repository.count(searchObj);
    }

    /**
     * Delete existing material number set
     * @param id the ID of the object to be deleted
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void deleteMaterialNumberSet(long id) {
        repository.delete(id);
    }

    /**
     * Create copy of selected material number set
     * @param sourceObjectId
     * @param loggedOnUserId
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of one or more persistent attribute values has failed
     * @return the id of the new object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public long copy(long sourceObjectId, long loggedOnUserId) {
        final MaterialNumberSet sourceObject = repository.findById(sourceObjectId);
        final MaterialNumberSet targetObject = repository.copy(sourceObject, null, loggedOnUserId);

        return targetObject.getId();
    }

    /**
     * Get all materials of a given material number set
     * @param id
     * @return a list of material objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<MaterialNumberSetMaterialsDTO> getMaterialsOfMaterialNumberSet(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_MATERIALNUMBER);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_SAPNUMBER);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_SHORTTEXT);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_MATERIALHIERARCHY);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_ID);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_OWNERLOCATIONCODE);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_MATERIALCLASSCODE);
        selectTokens.add(MaterialNumberSetMaterialsDTO.SELECT_MATERIALTYPECODE);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause("from MaterialNumberSet x join x.materials a join a.ownerLocation b join a.materialClass c join a.materialType d");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, MaterialNumberSetMaterialsDTO.class, selectTokens);
    }

    /**
     * Find material number set by its ID
     * @param id
     * @return the material number set object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public MaterialNumberSetViewDTO findMaterialNumberSetById(long id) {
        // Find persistent object
        final MaterialNumberSet materialNumberSet = repository.findById(id, true);

        final var dto = new MaterialNumberSetViewDTO();
        dto.setLabel(materialNumberSet.getLabel());
        dto.setId(materialNumberSet.getId());
        dto.setVersion(materialNumberSet.getVersion());
        dto.setCreationDate(materialNumberSet.getCreationDate());
        dto.setLastUpdate(materialNumberSet.getLastUpdate());

        return dto;
    }

    /**
     * Find material number set by its ID
     * @param id
     * @return the material number set object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public MaterialNumberSetUpdateDTO getMaterialNumberSetForUpdate(long id) {
        // Find persistent object
        final MaterialNumberSet materialNumberSet = repository.findById(id, true);

        final var dto = new MaterialNumberSetUpdateDTO();
        dto.setLabel(materialNumberSet.getLabel());
        dto.setId(materialNumberSet.getId());
        dto.setVersion(materialNumberSet.getVersion());
        dto.setCreationDate(materialNumberSet.getCreationDate());
        dto.setLastUpdate(materialNumberSet.getLastUpdate());

        dto.setMaterials(new ArrayList<>());

        for (final Material listElement : materialNumberSet.getMaterials()) {
            final var listDTO = new MaterialListDTO();
            listDTO.setId(listElement.getId());
            listDTO.setMaterialNumber(listElement.getMaterialNumber());

            dto.getMaterials().add(listDTO);
        }


        return dto;
    }

}
