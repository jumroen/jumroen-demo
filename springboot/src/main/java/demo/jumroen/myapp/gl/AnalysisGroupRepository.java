package demo.jumroen.myapp.gl;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnalysisGroupRepository extends JpaRepository<AnalysisGroup, String> {

    @Query("SELECT s FROM AnalysisGroup s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<AnalysisGroup> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM AnalysisGroup si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<AnalysisGroup> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM AnalysisGroup si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<AnalysisGroup> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
