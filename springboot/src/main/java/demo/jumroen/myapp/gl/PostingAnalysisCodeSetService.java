package demo.jumroen.myapp.gl;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import demo.jumroen.myapp.common.MyHelper;

import java.util.Map;
import java.util.Optional;

@Service
public class PostingAnalysisCodeSetService {

    private final PostingAnalysisCodeSetRepository repository;

    public PostingAnalysisCodeSetRepository getPostingAnalysisCodeSetRepository() {
        return repository;
    }

    public PostingAnalysisCodeSetService(PostingAnalysisCodeSetRepository repository) {
        this.repository = repository;
    }

    public Optional<PostingAnalysisCodeSet> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<PostingAnalysisCodeSet> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    @Transactional
    public PostingAnalysisCodeSet save(PostingAnalysisCodeSet entity) {
        return repository.save(entity);
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    public Page<PostingAnalysisCodeSet> enquiry(Map<String, String> filters, Pageable pageable) {
        String transactionId = (filters != null && filters.containsKey("id") && !filters.get("id").isEmpty())
            ? filters.get("id") : null;

        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByFilters(companyObjectId, transactionId, pageable);
    }
}
