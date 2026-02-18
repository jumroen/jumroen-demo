package demo.jumroen.myapp.tax;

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
public class WithholdingTaxService {

    private final WithholdingTaxRepository repository;

    @PersistenceContext
    private EntityManager em;

    public WithholdingTaxRepository getWithholdingTaxRepository() {
        return repository;
    }

    public WithholdingTaxService(WithholdingTaxRepository repository) {
        this.repository = repository;
    }

    public Optional<WithholdingTax> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<WithholdingTax> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    /**
     * Create a new WithholdingTax with default values
     */
    public WithholdingTax createNew() {
        WithholdingTax entity = new WithholdingTax();
        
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
    public WithholdingTax save(WithholdingTax entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    @Transactional
    public Page<WithholdingTax> enquiry(Map<String, String> filters, Pageable pageable) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return DynamicQueryHelper.enquiry(em, WithholdingTax.class, filters, pageable, companyObjectId);
    }
}
