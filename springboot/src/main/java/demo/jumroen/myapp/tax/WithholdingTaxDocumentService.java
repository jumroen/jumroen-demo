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
public class WithholdingTaxDocumentService {

    private final WithholdingTaxDocumentRepository repository;

    @PersistenceContext
    private EntityManager em;

    public WithholdingTaxDocumentRepository getWithholdingTaxDocumentRepository() {
        return repository;
    }

    public WithholdingTaxDocumentService(WithholdingTaxDocumentRepository repository) {
        this.repository = repository;
    }

    public Optional<WithholdingTaxDocument> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<WithholdingTaxDocument> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    /**
     * Create a new WithholdingTaxDocument with default values
     */
    public WithholdingTaxDocument createNew() {
        WithholdingTaxDocument entity = new WithholdingTaxDocument();
        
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
    public WithholdingTaxDocument save(WithholdingTaxDocument entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    @Transactional
    public Page<WithholdingTaxDocument> enquiry(Map<String, String> filters, Pageable pageable) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return DynamicQueryHelper.enquiry(em, WithholdingTaxDocument.class, filters, pageable, companyObjectId);
    }
}
