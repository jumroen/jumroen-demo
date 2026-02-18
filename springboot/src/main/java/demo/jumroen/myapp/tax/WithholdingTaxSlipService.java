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
public class WithholdingTaxSlipService {

    private final WithholdingTaxSlipRepository repository;

    @PersistenceContext
    private EntityManager em;

    public WithholdingTaxSlipRepository getWithholdingTaxSlipRepository() {
        return repository;
    }

    public WithholdingTaxSlipService(WithholdingTaxSlipRepository repository) {
        this.repository = repository;
    }

    public Optional<WithholdingTaxSlip> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<WithholdingTaxSlip> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    /**
     * Create a new WithholdingTaxSlip with default values
     */
    public WithholdingTaxSlip createNew() {
        WithholdingTaxSlip entity = new WithholdingTaxSlip();
        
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
    public WithholdingTaxSlip save(WithholdingTaxSlip entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    @Transactional
    public Page<WithholdingTaxSlip> enquiry(Map<String, String> filters, Pageable pageable) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return DynamicQueryHelper.enquiry(em, WithholdingTaxSlip.class, filters, pageable, companyObjectId);
    }
}
