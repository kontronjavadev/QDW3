package com.kontron.qdw.boundary.serial;

import com.kontron.qdw.domain.material.Material;
import com.kontron.qdw.domain.serial.*;
import net.sourceforge.jbizmo.commons.search.exception.*;
import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.DEFAULT_LIST_SIZE;
import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.WILDCARD;
import static net.sourceforge.jbizmo.commons.jpa.AbstractRepository.SMALL_LIST_SIZE;
import com.kontron.qdw.dto.service.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;

import jakarta.validation.ConstraintViolationException;
import com.kontron.qdw.dto.serial.*;
import com.kontron.qdw.dto.material.*;
import jakarta.inject.*;
import jakarta.ejb.*;
import jakarta.annotation.security.*;

import com.kontron.qdw.repository.material.MaterialRevisionRepository;
import com.kontron.qdw.repository.serial.*;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.search.dto.*;
import net.sourceforge.jbizmo.commons.repository.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class SerialObjectBoundaryService {
    @Generated
    private final SerialObjectRepository repository;

    private static final Collector<AssemblyCheckMaterialDTO, ?, Map<String, AssemblyCheckMaterialDTO>> TBI_PER_MAT_NR_COLLECTOR = Collectors.toMap(
            dto -> dto.getMaterialNumber().toUpperCase(),
            Function.identity(),
            (first, second) -> {
                // Gesamtsumme bilden
                int totalQuantity = first.getTraceBoMQuantity() + second.getTraceBoMQuantity();

                // Wenn 'first' eine echte Material-ID hat, aktualisiere und behalte 'first'
                if (first.getMaterialId() != -1L) {
                    first.setTraceBoMQuantity(totalQuantity);
                    return first;
                }
                // Ansonsten aktualisiere und behalte 'second' (selbst wenn beide -1L haben, ist es egal welches gewinnt)
                else {
                    second.setTraceBoMQuantity(totalQuantity);
                    return second;
                }
            });

    private static final Collector<AssemblyCheckMaterialDTO, ?, Map<String, AssemblyCheckMaterialDTO>> BI_PER_MAT_NR_COLLECTOR = Collectors.toMap(
            dto -> dto.getMaterialNumber().toUpperCase(),
            Function.identity(),
            (first, second) -> {
                first.setRevBomQuantity(first.getRevBomQuantity() + second.getRevBomQuantity());
                return first;
            });

    private final MaterialRevisionRepository matrevRepository;
    private final TraceBoMRepository tbRepository;

    /**
     * Default constructor
     */
    @Generated
    public SerialObjectBoundaryService() {
        repository = null;
        matrevRepository = null;
        tbRepository = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param repository
     */
    @Inject
    @Generated
    public SerialObjectBoundaryService(SerialObjectRepository repository, MaterialRevisionRepository matrevRepository,
            TraceBoMRepository tbRepository) {
        this.repository = repository;
        this.matrevRepository = matrevRepository;
        this.tbRepository = tbRepository;
    }



    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialObjectCompareDTO findCompareSerObj(long id) {
        // Find persistent object
        final SerialObject serialObject = repository.findById(id, true);

        final var dto = new SerialObjectCompareDTO();
        dto.setId(serialObject.getId());
        dto.setSerialNumber(serialObject.getSerialNumber());
        dto.setMaterialId(serialObject.getMaterial().getId());
        dto.setMaterialMaterialNumber(serialObject.getMaterial().getMaterialNumber());

        if (serialObject.getTraceBom() != null) {
            dto.setTraceBomId(serialObject.getTraceBom().getId());
        }

        return dto;
    }

    /**
     * Find serial object by its ID and calculates assembly differences.
     * @param id
     */
    @Customized
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialObjectAssemblyCheckDTO findSerialObjectAssemblyCheck(long id) {
        final SerialObject serialObject = repository.findById(id, true);

        final var dto = new SerialObjectAssemblyCheckDTO();
        dto.setId(serialObject.getId());
        dto.setSerialNumber(serialObject.getSerialNumber());

        if (serialObject.getTraceBom() == null) {
            return dto;
        }

        dto.setMaterialMaterialNumber(serialObject.getTraceBom().getMaterialRevision().getMaterial().getMaterialNumber());
        dto.setMaterialRevisionRevisionNumber(serialObject.getTraceBom().getMaterialRevision().getRevisionNumber());
        dto.setTraceBomLotNumber(serialObject.getTraceBom().getLotNumber());
        dto.setTraceBomOrderNumber(serialObject.getTraceBom().getOrderNumber());


        // Map an AssemblyCheckMaterialDTO zu Material-Nr. zu Trace-BoM und illegalen Trace-BoM aufbauen
        Stream<AssemblyCheckMaterialDTO> tbItemsStream = tbRepository.getTraceBoMItemsFetchMaterial(serialObject.getTraceBom().getId()).stream()
                .map(tbi -> {
                    Material m = tbi.getMaterial();
                    return new AssemblyCheckMaterialDTO(m.getId(), m.getMaterialNumber(),
                            m.getShortText(), m.getMaterialHierarchy(), m.getMaterialType().getCode(),
                            0, tbi.getQuantity(), 0L, tbi.getId());
                });

        Stream<AssemblyCheckMaterialDTO> illegalTbItemsStream = tbRepository.getIllegalTraceBoMItems(serialObject.getTraceBom().getId()).stream()
                .map(itbi -> new AssemblyCheckMaterialDTO(-1L, itbi.getMaterialNumber(), "ILLEGAL MATERIAL", "", "", 0, 1, -1L, -1L));


        Map<String, AssemblyCheckMaterialDTO> traceBoMMap = Stream.concat(tbItemsStream, illegalTbItemsStream)
                .collect(TBI_PER_MAT_NR_COLLECTOR);


        // Map an AssemblyCheckMaterialDTO zu Material-Nr. zu Revisions-BoM aufbauen
        Map<String, AssemblyCheckMaterialDTO> revBoMMap = serialObject.getTraceBom().getMaterialRevision() == null
                ? Collections.emptyMap()
                : CollectionUtils.emptyIfNull(matrevRepository.getBoMItemsFetchMaterial(serialObject.getTraceBom().getMaterialRevision().getId()))
                        .stream()
                        .filter(rbi -> rbi.getMaterial() != null) // Labels
                        .filter(rbi -> rbi.getQuantity() != null) // sollte auch nur bei Labels der Fall sein!
                        .map(rbi -> {
                            Material m = rbi.getMaterial();
                            return new AssemblyCheckMaterialDTO(m.getId(), m.getMaterialNumber(),
                                    m.getShortText(), m.getMaterialHierarchy(), m.getMaterialType().getCode(),
                                    rbi.getQuantity().intValue(), 0, rbi.getId(), 0);
                        })
                        .collect(BI_PER_MAT_NR_COLLECTOR);


        // Unterschiede berechnen

        // Schnittmenge der keys (Material-Ids) ermitteln
        Collection<String> intersectionOfKeys = CollectionUtils.intersection(traceBoMMap.keySet(), revBoMMap.keySet());

        // alle Werte der originMap einsammeln, deren key NICHT zur Schnittmenge gehört, die also NUR in der originMap vorkommen
        List<AssemblyCheckMaterialDTO> onlyInTraceBoM = traceBoMMap.values().stream()
                .filter(bomItem -> !intersectionOfKeys.contains(bomItem.getMaterialNumber()))
                .collect(Collectors.toList());

        // alle Werte der compareMap einsammeln, deren key NICHT zur Schnittmenge gehört, die also NUR in der compareMap vorkommen
        List<AssemblyCheckMaterialDTO> onlyInRevBoM = revBoMMap.values().stream()
                .filter(bomItem -> !intersectionOfKeys.contains(bomItem.getMaterialNumber()))
                .collect(Collectors.toList());

        List<AssemblyCheckMaterialDTO> diffQtys = new ArrayList<>();
        // alle Einträge, die in beiden Maps vorkommen, vergleichen, Differenz bilden und eine der Listen zuordnen
        for (String key : intersectionOfKeys) {
            AssemblyCheckMaterialDTO traceBoMEntry = traceBoMMap.get(key);
            AssemblyCheckMaterialDTO revBoMEntry = revBoMMap.get(key);
            // beide haben einen Wert, sichergestellt durch Schnittmengenbildung!

            int traceBoMQty = traceBoMEntry.getTraceBoMQuantity();
            int revBoMQty = revBoMEntry.getRevBomQuantity();

            if (traceBoMQty == revBoMQty) {
                // kein Unterschied in der Stückzahl, also nicht in Liste eintragen
                continue;
            }

            // traceBoMEntry verwenden, andere qty nachtragen und in Liste eintragen
            traceBoMEntry.setRevBomQuantity(revBoMQty);
            traceBoMEntry.setRevBomItemId(revBoMEntry.getRevBomItemId());
            diffQtys.add(traceBoMEntry);
        }


        onlyInTraceBoM.sort(
                Comparator.comparingInt((AssemblyCheckMaterialDTO tbi) -> "ILLEGAL MATERIAL".equals(tbi.getMaterialShortText()) ? 0 : 1)
                        .thenComparing(AssemblyCheckMaterialDTO::getMaterialNumber));

        onlyInRevBoM.sort(Comparator.comparing(AssemblyCheckMaterialDTO::getMaterialNumber));
        diffQtys.sort(Comparator.comparing(AssemblyCheckMaterialDTO::getMaterialNumber));

        dto.setOnlyInTraceBoMList(onlyInTraceBoM);
        dto.setOnlyInRevBoMList(onlyInRevBoM);
        dto.setDiffQtyList(diffQtys);

        return dto;
    }

    /**
     * Search for serial object objects
     * @param filter
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectCompareDTO> findSerialObjectsForCompare(String filter) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add("a.id");
        selectTokens.add("a.serialNumber");
        selectTokens.add("m.id");
        selectTokens.add("m.materialNumber");
        selectTokens.add("t.id");

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(SMALL_LIST_SIZE);
        searchObj.setFromClause("from SerialObject a "
                + "join a.material m "
                + "left join a.traceBom t ");

        final var filterField = searchObj.addSearchField("a.serialNumber", SearchFieldDataTypeEnum.STRING);
        filterField.setSortIndex(1);
        filterField.setSortOrder(SortDirectionEnum.ASC);
        if (filter != null && !filter.isEmpty() && !filter.equals(WILDCARD)) {
            filterField.setFilterCriteria(filter + WILDCARD);
        }

        return repository.search(searchObj, SerialObjectCompareDTO.class, selectTokens);
    }



    /**
     * Search for serial object objects
     * @param filter
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectListDTO> findSerialObjects(String filter) {
        if (filter != null && !filter.isEmpty() && !filter.equals(WILDCARD)) {
            try {
                Long.parseLong(filter);
            }
            catch (NumberFormatException e) {
                return Collections.emptyList();
            }
        }

        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectListDTO.SELECT_ID);
        selectTokens.add(SerialObjectListDTO.SELECT_SERIALNUMBER);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(SMALL_LIST_SIZE);
        searchObj.setFromClause("from SerialObject a");

        if (filter != null && !filter.isEmpty() && !filter.equals(WILDCARD)) {
            final var filterField = searchObj.addSearchField(SerialObjectListDTO.SELECT_SERIALNUMBER, SearchFieldDataTypeEnum.STRING);
            filterField.setFilterCriteria(filter);
            filterField.setSortIndex(1);
            filterField.setSortOrder(SortDirectionEnum.ASC);
        }

        return repository.search(searchObj, SerialObjectListDTO.class, selectTokens);
    }

    /**
     * Get all serial objects of a given serial object
     * @param id
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectSerialObjectsDTO> getSerialObjectsOfSerialObject(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_SERIALNUMBER);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_ASSEMBLYDATE);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_CUSTOMERSERIALNUMBER);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_PRODUCTIONORDERNUMBER);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_ID);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_MATERIALMATERIALNUMBER);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_MATERIALID);
        selectTokens.add(SerialObjectSerialObjectsDTO.SELECT_MATERIALSAPNUMBER);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause("from SerialObject x join x.serialObjects a join a.material b");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, SerialObjectSerialObjectsDTO.class, selectTokens);
    }

    /**
     * Delete existing serial object
     * @param id the ID of the object to be deleted
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void deleteSerialObject(long id) {
        repository.delete(id);
    }

    /**
     * Create copy of selected serial object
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
        final SerialObject sourceObject = repository.findById(sourceObjectId);
        final SerialObject targetObject = repository.copy(sourceObject, null, loggedOnUserId);

        return targetObject.getId();
    }

    /**
     * Find serial object by its ID
     * @param id
     * @return the serial object object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialObjectDTO findSerialObjectById(long id) {
        // Find persistent object
        final SerialObject serialObject = repository.findById(id, true);

        final var dto = new SerialObjectDTO();
        dto.setSerialNumber(serialObject.getSerialNumber());
        dto.setAssemblyDate(serialObject.getAssemblyDate());
        dto.setCustomerSerialNumber(serialObject.getCustomerSerialNumber());
        dto.setProductionOrderNumber(serialObject.getProductionOrderNumber());
        dto.setId(serialObject.getId());
        dto.setVersion(serialObject.getVersion());
        dto.setCreationDate(serialObject.getCreationDate());
        dto.setLastUpdate(serialObject.getLastUpdate());
        dto.setMaterial(new MaterialListDTO());
        dto.getMaterial().setId(serialObject.getMaterial().getId());
        dto.getMaterial().setMaterialNumber(serialObject.getMaterial().getMaterialNumber());

        if (serialObject.getParentObject() != null) {
            dto.setParentObject(new SerialObjectListDTO());
            dto.getParentObject().setId(serialObject.getParentObject().getId());
            dto.getParentObject().setSerialNumber(serialObject.getParentObject().getSerialNumber());
        }


        if (serialObject.getTraceBom() != null) {
            dto.setTraceBom(new TraceBoMListDTO());
            dto.getTraceBom().setId(serialObject.getTraceBom().getId());
        }

        dto.setMaterialSapNumber(serialObject.getMaterial().getSapNumber());

        return dto;
    }

    /**
     * Find serial object by its ID
     * @param id
     * @return the serial object object
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public SerialObjectListDTO findListSerialObject(long id) {
        // Find persistent object
        final SerialObject serialObject = repository.findById(id, true);

        final var dto = new SerialObjectListDTO();
        dto.setId(serialObject.getId());
        dto.setSerialNumber(serialObject.getSerialNumber());

        return dto;
    }

    /**
     * Search for serial object objects
     * @param searchObj a generic container that holds filter criteria
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectTraceBoMSearchDTO> searchAllSerialObjectTraceBoMs(SearchDTO searchObj) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_SERIALNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_ASSEMBLYDATE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_CUSTOMERSERIALNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_PRODUCTIONORDERNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_ID);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMSUPPLIERCODE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMSUPPLIERNAME);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMDELIVERYNOTENUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVID);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVMATID);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVMATMATERIALNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVMATSAPNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVMATMATERIALHIERARCHY);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVMATSHORTTEXT);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMID);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMATID);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMATMATERIALNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMATSAPNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMATMATERIALHIERARCHY);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMATSHORTTEXT);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMMATREVREVISIONNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMPRODUCTIONDATE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMORDERNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMLOTNUMBER);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMMANUFACTURERNAME);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMORDERCODE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMDATECODE);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMQUANTITY);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMINFOFIELD1);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMTBOMITEMINFOFIELD2);
        selectTokens.add(SerialObjectTraceBoMSearchDTO.SELECT_TBOMID);

        searchObj.setFromClause(
                "from SerialObject a left join a.traceBom f join f.materialRevision h join f.supplier i join f.traceBoMItems j join h.material m join j.material u");

        return repository.search(searchObj, SerialObjectTraceBoMSearchDTO.class, selectTokens);
    }

    /**
     * Count serial object objects
     * @param searchObj the query criteria
     * @return the number of objects a query would return
     * @throws GeneralSearchException if the count operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public long countAllSerialObjectTraceBoMs(SearchDTO searchObj) {
        searchObj.setFromClause(
                "from SerialObject a left join a.traceBom f join f.materialRevision h join f.supplier i join f.traceBoMItems j join h.material m join j.material u");

        return repository.count(searchObj);
    }

    /**
     * Search for serial object objects
     * @param searchObj a generic container that holds filter criteria
     * @return a list of serial object objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectSearchDTO> searchAllSerialObjects(SearchDTO searchObj) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectSearchDTO.SELECT_SERIALNUMBER);
        selectTokens.add(SerialObjectSearchDTO.SELECT_ASSEMBLYDATE);
        selectTokens.add(SerialObjectSearchDTO.SELECT_CUSTOMERSERIALNUMBER);
        selectTokens.add(SerialObjectSearchDTO.SELECT_PRODUCTIONORDERNUMBER);
        selectTokens.add(SerialObjectSearchDTO.SELECT_ID);
        selectTokens.add(SerialObjectSearchDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectSearchDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATMATERIALNUMBER);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATID);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATSAPNUMBER);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATMATERIALHIERARCHY);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATSHORTTEXT);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATOWNERLOCATIONCODE);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATMATERIALTYPECODE);
        selectTokens.add(SerialObjectSearchDTO.SELECT_MATMATERIALCLASSCODE);

        searchObj.setFromClause("from SerialObject a join a.material b join b.ownerLocation h join b.materialClass i join b.materialType j");

        return repository.search(searchObj, SerialObjectSearchDTO.class, selectTokens);
    }

    /**
     * Count serial object objects
     * @param searchObj the query criteria
     * @return the number of objects a query would return
     * @throws GeneralSearchException if the count operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public long countAllSerialObjects(SearchDTO searchObj) {
        searchObj.setFromClause("from SerialObject a join a.material b join b.ownerLocation h join b.materialClass i join b.materialType j");

        return repository.count(searchObj);
    }

    /**
     * Get all arrivals of a given serial object
     * @param id
     * @return a list of arrival objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectArrivalsDTO> getArrivalsOfSerialObject(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_ARRIVALDATE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_ORDERNUMBER);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_ID);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MOVEMENTTYPECODE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_PLANTCODE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_SUPPLIERNAME);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_SUPPLIERCODE);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MATREVID);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_SERIALOBJECTID);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MATREVMATID);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MATREVMATMATERIALNUMBER);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MATREVMATSAPNUMBER);
        selectTokens.add(SerialObjectArrivalsDTO.SELECT_MATREVREVISIONNUMBER);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause(
                "from SerialObject x join x.arrivals a join a.materialRevision b join a.movementType c join a.plant d join a.serialObject e join a.supplier f join b.material g");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, SerialObjectArrivalsDTO.class, selectTokens);
    }

    /**
     * Get all shipments of a given serial object
     * @param id
     * @return a list of shipment objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectShipmentsDTO> getShipmentsOfSerialObject(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_ORDERNUMBER);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_SHIPMENTDATE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_ID);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_CUSTOMERNAME);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_CUSTOMERCODE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MOVEMENTTYPECODE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_PLANTCODE);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MATREVID);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_SERIALOBJECTID);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MATREVMATID);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MATREVMATMATERIALNUMBER);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MATREVMATSAPNUMBER);
        selectTokens.add(SerialObjectShipmentsDTO.SELECT_MATREVREVISIONNUMBER);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause(
                "from SerialObject x join x.shipments a join a.customer b join a.materialRevision c join a.movementType d join a.plant e join a.serialObject f join c.material g");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, SerialObjectShipmentsDTO.class, selectTokens);
    }

    /**
     * Get all service messages of a given serial object
     * @param id
     * @return a list of service message objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectServiceMessagesDTO> getServiceMessagesOfSerialObject(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_ANALYSISTEXT);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_BASICFINISHDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_BASICSTARTDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_CAUSETEXT);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_CUSTOMERFAILURE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_DEFECTCOMPONENT);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_DELIVERYNOTENUMBER);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_DESIGNATOR);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_EPIDEMICFAILURE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_ERRORID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_INTERNALARRIVALDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_INTERNALSHIPMENTDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_ORIGIN);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRDESCRIPTION);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_SERVICEMESSAGEID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_ID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_PLANTCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_SERVICEORDERCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRSTATECODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_MATREVID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_SERIALOBJECTID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_MATREVMATID);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_MATREVMATMATERIALNUMBER);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_MATREVMATSAPNUMBER);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_MATREVREVISIONNUMBER);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRLOCATIONCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_RMATYPECODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRSERVICECODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRERRORCODECODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRERRORCODEGROUPNAME);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_FAULTANALYSISCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_FAULTANALYSISSHORTTEXT);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRTASKCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_REPAIRTASKSHORTTEXT);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_EXTERNALSUPPLIERCODE);
        selectTokens.add(SerialObjectServiceMessagesDTO.SELECT_EXTERNALSUPPLIERNAME);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause(
                "from SerialObject x join x.serviceMessages a left join a.externalSupplier b join a.materialRevision c join a.plant d join a.serialObject e join a.serviceOrder f left join a.faultAnalysis h left join a.rMAType i left join a.repairErrorCode j left join a.repairLocation k left join a.repairService l join a.repairState m left join a.repairTask n join c.material p");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, SerialObjectServiceMessagesDTO.class, selectTokens);
    }

    /**
     * Get all assembly records of a given serial object
     * @param id
     * @return a list of assembly record objects
     * @throws GeneralSearchException if the search operation has failed
     */
    @Generated
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<SerialObjectAssemblyRecordsDTO> getAssemblyRecordsOfSerialObject(long id) {
        // Collect the select tokens of all fields that should be fetched
        final var selectTokens = new ArrayList<String>();
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_ASSEMBLYDATE);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_PRODUCTIONORDERNUMBER);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_ID);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_CREATIONDATE);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_LASTUPDATE);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_MATREVID);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_PARENTSERIALOBJECTID);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_SERIALOBJECTID);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_SERIALOBJECTSERIALNUMBER);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_MATREVMATID);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_MATREVMATMATERIALNUMBER);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_MATREVMATSAPNUMBER);
        selectTokens.add(SerialObjectAssemblyRecordsDTO.SELECT_MATREVREVISIONNUMBER);

        // Initialize the search object
        final var searchObj = new SearchDTO();
        searchObj.setExactFilterMatch(true);
        searchObj.setCaseSensitive(true);
        searchObj.setMaxResult(DEFAULT_LIST_SIZE);
        searchObj.setFromClause(
                "from SerialObject x join x.assemblyRecords a join a.materialRevision b join a.parentSerialObject c join a.serialObject d join b.material j");

        final var parentFilterField = searchObj.addSearchField("x.id", SearchFieldDataTypeEnum.LONG);
        parentFilterField.setFilterCriteria(Long.toString(id));

        return repository.search(searchObj, SerialObjectAssemblyRecordsDTO.class, selectTokens);
    }

}
