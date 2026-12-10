package com.kontron.qdw.repository.material;

import org.apache.commons.collections4.CollectionUtils;
import com.kontron.qdw.domain.material.*;
import com.kontron.qdw.domain.base.*;
import java.util.*;
import org.apache.commons.lang3.StringUtils;
import com.kontron.util.text.StringUtil;
import java.util.stream.Collectors;
import jakarta.persistence.*;
import net.sourceforge.jbizmo.commons.jpa.*;
import jakarta.inject.*;
import jakarta.ejb.*;
import jakarta.validation.*;
import net.sourceforge.jbizmo.commons.annotation.Customized;
import net.sourceforge.jbizmo.commons.repository.*;
import net.sourceforge.jbizmo.commons.annotation.Generated;

@Stateless
public class MaterialRepository extends AbstractRepository<Material, Long> {
    @Generated
    private static final String PARAM_MATERIALNUMBER = "materialNumber";
    @Generated
    private static final String PARAM_SAPNUMBER = "sapNumber";
    @Generated
    private static final String PARAM_ID = "id";
    @Generated
    private final MaterialRevisionRepository materialRevisionManager;

    /**
     * Default constructor
     */
    @Generated
    public MaterialRepository() {
        this.materialRevisionManager = null;
    }

    /**
     * Constructor for injecting all required beans
     * @param materialRevisionManager
     */
    @Inject
    @Generated
    public MaterialRepository(MaterialRevisionRepository materialRevisionManager) {
        this.materialRevisionManager = materialRevisionManager;
    }



    /**
     * Find material by sapNumber
     * (Original wirft eine Exception, wenn das Ergebnis nicht eindeutig ist)
     * 
     * @return Material oder das zuletzt erstellte, wenn nicht eindeutig oder <code>null</code> wenn keines gefunden
     */
    @Customized
    public Material findBySapNumber(String sapNumber) {
        List<Material> resultList = em
                .createQuery("select a "
                        + "from Material a "
                        + "where a.sapNumber = :paramSapNr "
                        + "order by a.creationDate desc", Material.class)
                .setParameter("paramSapNr", sapNumber)
                .setMaxResults(1)
                .getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return null;
        }
        return resultList.getFirst();
    }

    /**
     * Finde Materialien nach SAP-Nummern.
     * <p/>
     * Diese Methode ist speziell für den SAP-Import (Material, BoM und OrderItems). Es wird im Bulk gesucht. Die zurückgegebene Map
     * beinhaltet <em>immer</em> alle keys, auch wenn kein Eintrag gefunden wird, um dem Import zu signalsieren, dass eben
     * kein passender Eintrag vorhanden ist.
     * 
     * @return Map mit den gesuchten keys und den gefundenen Einträgen
     */
    public Map<String, Material> findBySAPNumbers(Collection<String> sapNummern, boolean fetchRevisions) {
        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where a.sapNumber in :paramSapNrn "
                + "order by a.sapNumber, a.creationDate desc";
        List<Material> resultList = em
                .createQuery(stmt, Material.class)
                .setParameter("paramSapNrn", sapNummern)
                .getResultList();

        // touch: Map mit allen keys und value null erzeugen, damit
        Map<String, Material> resultMap = new HashMap<>();
        sapNummern.stream().forEach(key -> resultMap.put(key, null));

        resultMap.putAll(resultList.stream()
                .collect(Collectors.groupingBy(Material::getSapNumber,
                        Collectors.reducing(null, (first, second) -> first == null ? second : first))));

        return resultMap;
    }

    /**
     * Finde Materialien nach Material-Nummern. Rückgabe-Map nach SAP-Nummern (im Gegensatz zu {@link #findByMaterialNumbers(Collection, boolean)})!
     * <p/>
     * Diese Methode ist speziell für den SAP-Import (Material und BoM). Es wird im Bulk gesucht. Die zurückgegebene
     * Map beinhaltet SAP-Nummern als keys.
     * 
     * @return Map mit den gesuchten keys und den gefundenen Einträgen
     */
    public Map<String, Material> alternativelyFindByMaterialNumbers(Collection<String> materialNummern, boolean fetchRevisions) {
        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where a.materialNumber in :paramMatNrn "
                + "order by a.sapNumber, a.creationDate desc";
        List<Material> resultList = em
                .createQuery(stmt, Material.class)
                .setParameter("paramMatNrn", materialNummern)
                .getResultList();

        return resultList.stream()
                .collect(Collectors.groupingBy(Material::getSapNumber,
                        Collectors.reducing(null, (first, second) -> first == null ? second : first)));
    }

    /**
     * Finde Materialien nach Material-Nummern. Rückgabe-Map nach Material-Nummern (im Gegensatz zu {@link #alternativelyFindByMaterialNumbers(Collection, boolean)})!
     * <p/>
     * Diese Methode ist speziell für den SAP-Import (Material, BoM und OrderItems). Es wird im Bulk gesucht. Die zurückgegebene
     * Map beinhaltet Material-Nummern als keys. Da ein Material zur Materialnummer eine andere SAP-Nummer haben könnte, würde dies mit der Schwester-Method nicht festgestellt,
     * da ein neuer Eintrag erzeugt würde.
     * 
     * @return Map mit den gesuchten keys und den gefundenen Einträgen
     */
    public Map<String, Material> findByMaterialNumbers(Collection<String> materialNummern, boolean fetchRevisions) {
        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where a.materialNumber in :paramMatNrn "
                + "order by a.materialNumber, a.creationDate desc";
        List<Material> resultList = em
                .createQuery(stmt, Material.class)
                .setParameter("paramMatNrn", materialNummern)
                .getResultList();

        return resultList.stream()
                .collect(Collectors.groupingBy(Material::getMaterialNumber,
                        Collectors.reducing(null, (first, second) -> first == null ? second : first)));
    }

    /**
     * Finde Materialien nach Material-Nummern. Rückgabe ist hier schlicht die Ergebnisliste, im Gegensatz zu {@link #findByMaterialNumbers(Collection, boolean)}.
     * 
     * @return Liste der gefundenen Einträgen
     */
    public List<Material> findByMaterialNumbersPlain(Collection<String> materialNummern, boolean fetchRevisions) {
        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where a.materialNumber in :paramMatNrn "
                + "order by a.materialNumber, a.creationDate desc";
        return em
                .createQuery(stmt, Material.class)
                .setParameter("paramMatNrn", materialNummern)
                .getResultList();
    }

    /**
     * Finde Materialien nach Material-Nummern oder per Wildcard.
     * 
     * @return Liste der gefundenen Einträgen
     */
    public List<Material> findByMaterialNumbersWildcard(Collection<String> materialNummern, boolean fetchRevisions) {
        List<String> matNrOhneWildcard = new ArrayList<>();
        List<String> matNrMitWildcard = new ArrayList<>();

        materialNummern.stream()
                .filter(StringUtils::isNotEmpty)
                .forEach(matNr -> {
                    if (matNr.contains("%")) {
                        matNrMitWildcard.add(matNr);
                    }
                    else {
                        matNrOhneWildcard.add(matNr);
                    }
                });

        boolean reg = !matNrOhneWildcard.isEmpty();
        boolean wc = !matNrMitWildcard.isEmpty();
        boolean beide = reg && wc;

        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where ";
        if (reg) {
            stmt += "a.materialNumber in :paramMatNrn ";
        }
        if (beide) {
            stmt += "or ";
        }
        if (wc) {
            stmt += StringUtil.collectionToSqlLikeString("a.materialNumber", matNrMitWildcard, false, false) + " ";
        }

        stmt += "order by a.materialNumber, a.creationDate desc";

        TypedQuery<Material> query = em.createQuery(stmt, Material.class);
        if (reg) {
            query.setParameter("paramMatNrn", matNrOhneWildcard);
        }
        return query.getResultList();
    }

    /**
     * Finde Materialien nach Ids
     * 
     * @return Liste der gefundenen Einträgen
     */
    public List<Material> findByIds(Collection<Long> ids, boolean fetchRevisions) {
        String stmt = "select a "
                + "from Material a "
                + (fetchRevisions ? "left join fetch a.revisions " : "")
                + "where a.id in :ids ";
        return em
                .createQuery(stmt, Material.class)
                .setParameter("ids", ids)
                .getResultList();
    }



    /**
     * Find a persistent material by using the primary key of the provided object
     * @param material
     * @return the material or null if the object could not be found
     */
    @Generated
    public Material findById(Material material) {
        return findById(material.getId());
    }

    /**
     * Merge the material object
     * @param material
     * @param performChecks flag that controls if internal data integrity checks should be performed
     * @param performFlush flag that controls if the database synchronization should be performed immediately
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     * @return the merged material object
     */
    @Generated
    public Material merge(Material material, boolean performChecks, boolean performFlush) {
        // Perform unique key checks
        if (performChecks && existsByIdAndMaterialNumber(material.getId(), material.getMaterialNumber())) {
            throw new UniqueConstraintViolationException("Material with material number '" + material.getMaterialNumber() + "' already exists!");
        }

        if (performChecks && existsByIdAndSapNumber(material.getId(), material.getSapNumber())) {
            throw new UniqueConstraintViolationException("Material with sap number '" + material.getSapNumber() + "' already exists!");
        }

        return merge(material, performFlush);
    }

    /**
     * Persist the material object
     * @param material
     * @param performChecks flag that controls if internal data integrity checks should be performed
     * @param performFlush flag that controls if the database synchronization should be performed immediately
     * @param performRefresh flag that controls if a refresh operation should be performed after persist
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     * @return the persisted material object
     */
    @Generated
    public Material persist(Material material, boolean performChecks, boolean performFlush, boolean performRefresh) {
        // Perform unique key checks
        if (performChecks && existsByMaterialNumber(material.getMaterialNumber())) {
            throw new UniqueConstraintViolationException("Material with material number '" + material.getMaterialNumber() + "' already exists!");
        }

        if (performChecks && existsBySapNumber(material.getSapNumber())) {
            throw new UniqueConstraintViolationException("Material with sap number '" + material.getSapNumber() + "' already exists!");
        }

        return persist(material, performFlush, performRefresh);
    }

    /**
     * Create a deep copy of the given material
     * @param sourceObject
     * @param targetObject
     * @param loggedOnUserId
     * @throws UniqueConstraintViolationException if a unique constraint check has failed
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     * @return the new material
     */
    @Generated
    public Material copy(Material sourceObject, Material targetObject, long loggedOnUserId) {
        boolean flushAndRefresh = false;

        if (targetObject == null) {
            flushAndRefresh = true;

            targetObject = new Material();
        }

        targetObject.setMaterialNumber("N/A");
        targetObject.setSapNumber(sourceObject.getSapNumber());
        targetObject.setShortText(sourceObject.getShortText());
        targetObject.setComment(sourceObject.getComment());
        targetObject.setFitValue(sourceObject.getFitValue());
        targetObject.setMaterialHierarchy(sourceObject.getMaterialHierarchy());
        targetObject.setSearchSubAssemblies(sourceObject.isSearchSubAssemblies());
        targetObject.setOwnerLocation(sourceObject.getOwnerLocation());
        targetObject.setMaterialClass(sourceObject.getMaterialClass());
        targetObject.setMaterialType(sourceObject.getMaterialType());

        targetObject = persist(targetObject, true, false, false);

        for (final MaterialRevision materialRevision : sourceObject.getRevisions()) {
            var newMaterialRevision = new MaterialRevision();
            newMaterialRevision.setMaterial(targetObject);

            newMaterialRevision = materialRevisionManager.copy(materialRevision, newMaterialRevision, loggedOnUserId);
            targetObject.getRevisions().add(newMaterialRevision);
        }

        for (final ProductLine productLine : sourceObject.getProductLines()) {
            targetObject.getProductLines().add(productLine);
        }

        if (flushAndRefresh) {
            // Call the flush() method in order to force the database insert immediately!
            em.flush();

            // Get a fully attached version of the entity
            em.refresh(targetObject);
        }

        return targetObject;
    }

    /**
     * Check if the given material already exists
     * @param materialNumber
     * @return true if the material already exists
     */
    @Generated
    public boolean existsByMaterialNumber(String materialNumber) {
        if (materialNumber == null) {
            throw new IllegalArgumentException("Parameter \"materialNumber\" must not be null!");
        }

        final TypedQuery<Long> query = em.createNamedQuery(Material.NQ_UK_EXISTS_BY_MATERIALNUMBER, Long.class);
        query.setParameter(PARAM_MATERIALNUMBER, materialNumber);

        return query.getSingleResult() != 0;
    }

    /**
     * Check if the given material already exists
     * @param id
     * @param materialNumber
     * @return true if the material already exists
     */
    @Generated
    public boolean existsByIdAndMaterialNumber(long id, String materialNumber) {
        if (materialNumber == null) {
            throw new IllegalArgumentException("Parameter \"materialNumber\" must not be null!");
        }

        final TypedQuery<Long> query = em.createNamedQuery(Material.NQ_UK_EXISTS_BY_MATERIALNUMBER_AND_ID, Long.class);
        query.setFlushMode(FlushModeType.COMMIT);
        query.setParameter(PARAM_ID, id);
        query.setParameter(PARAM_MATERIALNUMBER, materialNumber);

        return query.getSingleResult() != 0;
    }

    /**
     * Search for material objects by using the provided parameters
     * @param materialNumber
     * @return a list that contains all material objects that match the provided filter criteria
     */
    @Generated
    public List<Material> searchByMaterialNumber(String materialNumber) {
        final TypedQuery<Material> query = em.createNamedQuery(Material.NQ_UK_SEARCH_BY_MATERIALNUMBER, Material.class);
        query.setParameter(PARAM_MATERIALNUMBER, materialNumber);

        return query.getResultList();
    }

    /**
     * Find a persistent material object by using the provided parameters
     * @param materialNumber
     * @return the material object or null if it could not be found
     * @throws IllegalStateException if the query returned more than one object
     */
    @Generated
    public Material findByMaterialNumber(String materialNumber) {
        final TypedQuery<Material> query = em.createNamedQuery(Material.NQ_UK_FIND_BY_MATERIALNUMBER, Material.class);
        query.setParameter(PARAM_MATERIALNUMBER, materialNumber);

        final List<Material> resultList = query.getResultList();

        if (resultList.size() <= 1) {
            return resultList.stream().findFirst().orElse(null);
        }

        throw new IllegalStateException("Non unique result!");
    }

    /**
     * Check if the given material already exists
     * @param sapNumber
     * @return true if the material already exists
     */
    @Generated
    public boolean existsBySapNumber(String sapNumber) {
        if (sapNumber == null) {
            throw new IllegalArgumentException("Parameter \"sapNumber\" must not be null!");
        }

        final TypedQuery<Long> query = em.createNamedQuery(Material.NQ_UK_EXISTS_BY_SAPNUMBER, Long.class);
        query.setParameter(PARAM_SAPNUMBER, sapNumber);

        return query.getSingleResult() != 0;
    }

    /**
     * Check if the given material already exists
     * @param id
     * @param sapNumber
     * @return true if the material already exists
     */
    @Generated
    public boolean existsByIdAndSapNumber(long id, String sapNumber) {
        if (sapNumber == null) {
            throw new IllegalArgumentException("Parameter \"sapNumber\" must not be null!");
        }

        final TypedQuery<Long> query = em.createNamedQuery(Material.NQ_UK_EXISTS_BY_SAPNUMBER_AND_ID, Long.class);
        query.setFlushMode(FlushModeType.COMMIT);
        query.setParameter(PARAM_ID, id);
        query.setParameter(PARAM_SAPNUMBER, sapNumber);

        return query.getSingleResult() != 0;
    }

    /**
     * Search for material objects by using the provided parameters
     * @param sapNumber
     * @return a list that contains all material objects that match the provided filter criteria
     */
    @Generated
    public List<Material> searchBySapNumber(String sapNumber) {
        final TypedQuery<Material> query = em.createNamedQuery(Material.NQ_UK_SEARCH_BY_SAPNUMBER, Material.class);
        query.setParameter(PARAM_SAPNUMBER, sapNumber);

        return query.getResultList();
    }

    /**
     * Get the location of this material
     * @param id
     * @return the location of this material, or null if it could not be found
     */
    @Generated
    public Location getOwnerLocation(long id) {
        final TypedQuery<Location> query = em.createNamedQuery(Material.NQ_GET_OWNERLOCATION, Location.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList().stream().findFirst().orElse(null);
    }

    /**
     * Get the material class of this material
     * @param id
     * @return the material class of this material, or null if it could not be found
     */
    @Generated
    public MaterialClass getMaterialClass(long id) {
        final TypedQuery<MaterialClass> query = em.createNamedQuery(Material.NQ_GET_MATERIALCLASS, MaterialClass.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList().stream().findFirst().orElse(null);
    }

    /**
     * Get the material type of this material
     * @param id
     * @return the material type of this material, or null if it could not be found
     */
    @Generated
    public MaterialType getMaterialType(long id) {
        final TypedQuery<MaterialType> query = em.createNamedQuery(Material.NQ_GET_MATERIALTYPE, MaterialType.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList().stream().findFirst().orElse(null);
    }

    /**
     * Get all material revisions of this material
     * @param id
     * @return a list of material revisions of this material
     */
    @Generated
    public List<MaterialRevision> getRevisions(long id) {
        final TypedQuery<MaterialRevision> query = em.createNamedQuery(Material.NQ_GET_REVISIONS, MaterialRevision.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList();
    }

    /**
     * Change the 'ownerLocation' attribute of this material
     * @param id
     * @param ownerLocation
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     */
    @Generated
    public void setOwnerLocation(long id, Location ownerLocation) {
        final Material bean = findById(id, true);

        bean.setOwnerLocation(ownerLocation);
    }

    /**
     * Change the 'materialClass' attribute of this material
     * @param id
     * @param materialClass
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     */
    @Generated
    public void setMaterialClass(long id, MaterialClass materialClass) {
        final Material bean = findById(id, true);

        bean.setMaterialClass(materialClass);
    }

    /**
     * Change the 'materialType' attribute of this material
     * @param id
     * @param materialType
     * @throws ConstraintViolationException if the validation of the persistent attributes has failed
     */
    @Generated
    public void setMaterialType(long id, MaterialType materialType) {
        final Material bean = findById(id, true);

        bean.setMaterialType(materialType);
    }

    /**
     * Get all product lines of this material
     * @param id
     * @return a list of product lines of this material
     */
    @Generated
    public List<ProductLine> getProductLines(long id) {
        final TypedQuery<ProductLine> query = em.createNamedQuery(Material.NQ_GET_PRODUCTLINES, ProductLine.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList();
    }

    /**
     * Get all material number sets of this material
     * @param id
     * @return a list of material number sets of this material
     */
    @Generated
    public List<MaterialNumberSet> getMaterialNumberSets(long id) {
        final TypedQuery<MaterialNumberSet> query = em.createNamedQuery(Material.NQ_GET_MATERIALNUMBERSETS, MaterialNumberSet.class);
        query.setParameter(PARAM_ID, id);

        return query.getResultList();
    }

    /**
     * Remove the persistent product line object from the corresponding list of this material
     * @param id
     * @param productLine
     */
    @Generated
    public void removeProductLineFromProductLines(long id, ProductLine productLine) {
        final Material bean = findById(id, true);

        for (final ProductLine item : bean.getProductLines()) {
            if (productLine.getId() == item.getId()) {
                bean.getProductLines().remove(item);
                return;
            }
        }
    }

    /**
     * Add the persistent product line object to the corresponding list of this material
     * @param id
     * @param productLine
     * @throws DuplicateCollectionEntryException if the caller tries to add an element to the collection twice
     */
    @Generated
    public void addProductLineToProductLines(long id, ProductLine productLine) {
        final Material bean = findById(id, true);

        // Prevent duplicate entries
        for (final ProductLine item : bean.getProductLines()) {
            if (productLine.getId() == item.getId()) {
                throw new DuplicateCollectionEntryException("Entry already exists in this collection!");
            }
        }

        bean.getProductLines().add(productLine);
    }

}
