package demo.jumroen.myapp.gl;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnalysisCodeRepository extends JpaRepository<AnalysisCode, String> {

    @Query("SELECT s FROM AnalysisCode s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<AnalysisCode> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM AnalysisCode si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<AnalysisCode> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM AnalysisCode si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<AnalysisCode> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
