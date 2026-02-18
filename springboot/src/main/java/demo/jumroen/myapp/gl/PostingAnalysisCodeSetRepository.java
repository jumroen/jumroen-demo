package demo.jumroen.myapp.gl;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostingAnalysisCodeSetRepository extends JpaRepository<PostingAnalysisCodeSet, String> {

    @Query("SELECT s FROM PostingAnalysisCodeSet s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<PostingAnalysisCodeSet> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM PostingAnalysisCodeSet si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<PostingAnalysisCodeSet> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM PostingAnalysisCodeSet si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<PostingAnalysisCodeSet> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
