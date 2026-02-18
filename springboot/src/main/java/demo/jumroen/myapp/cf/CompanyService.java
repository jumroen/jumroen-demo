package demo.jumroen.myapp.cf;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import demo.jumroen.myapp.common.DynamicQueryHelper;
import demo.jumroen.myapp.common.MyHelper;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Service
public class CompanyService {

    private final CompanyRepository repository;

    @PersistenceContext
    private EntityManager em;

    public CompanyRepository getCompanyRepository() {
        return repository;
    }

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    public Optional<Company> findByObjectId(String objectId) {
        return repository.findByObjectId(objectId);
    }

    public Optional<Company> findByTransactionId(String transactionId) {
        return repository.findByTransactionId(transactionId);
    }

    /**
     * Create a new Company with default values
     */
    public Company createNew() {
        Company entity = new Company();
        
        // Set default dates
        Date now = new Date();
        //entity.setEntryDate(now);
        //entity.setModifiedDate(now);
        
        // TODO: Set other default values here
        // Example:
        // entity.setTransactionSource(MyHelper.getTransactionSourceById("DEFAULT_CODE"));
        // entity.setStatus(0);
        
        return entity;
    }

    @Transactional
    public Company save(Company entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    @Transactional
    public Page<Company> enquiry(Map<String, String> filters, Pageable pageable) {
        return DynamicQueryHelper.enquiry(em, Company.class, filters, pageable, null);
    }
}
