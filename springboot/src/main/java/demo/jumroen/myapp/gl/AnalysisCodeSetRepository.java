package demo.jumroen.myapp.gl;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnalysisCodeSetRepository extends JpaRepository<AnalysisCodeSet, String> {

    @Query("SELECT s FROM AnalysisCodeSet s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<AnalysisCodeSet> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM AnalysisCodeSet si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<AnalysisCodeSet> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM AnalysisCodeSet si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<AnalysisCodeSet> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
