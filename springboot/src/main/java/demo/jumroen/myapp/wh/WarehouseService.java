package demo.jumroen.myapp.wh;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.DynamicQueryHelper;
import demo.jumroen.myapp.common.MyHelper;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Service
public class WarehouseService {

    private final WarehouseRepository repository;

    @PersistenceContext
    private EntityManager em;

    public WarehouseRepository getWarehouseRepository() {
        return repository;
    }

    public WarehouseService(WarehouseRepository repository) {
        this.repository = repository;
    }

    public Optional<Warehouse> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<Warehouse> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    /**
     * Create a new Warehouse with default values
     */
    public Warehouse createNew() {
        Warehouse entity = new Warehouse();
        
        // Set default dates
        Date now = new Date();
        //entity.setEntryDate(now);
        //entity.setModifiedDate(now);
        
        // Set company
        Company company = MyHelper.getActiveCompany();
        entity.setCompany(company);
        
        // TODO: Set other default values here
        // Example:
        // entity.setTransactionSource(MyHelper.getTransactionSourceById("DEFAULT_CODE"));
        // entity.setStatus(0);
        
        return entity;
    }

    @Transactional
    public Warehouse save(Warehouse entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    @Transactional
    public Page<Warehouse> enquiry(Map<String, String> filters, Pageable pageable) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return DynamicQueryHelper.enquiry(em, Warehouse.class, filters, pageable, companyObjectId);
    }
}
