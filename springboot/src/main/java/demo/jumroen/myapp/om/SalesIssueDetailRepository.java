package demo.jumroen.myapp.om;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SalesIssueDetailRepository extends JpaRepository<SalesIssueDetail, String> {

    @Query("SELECT s FROM SalesIssueDetail s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<SalesIssueDetail> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM SalesIssueDetail si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<SalesIssueDetail> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM SalesIssueDetail si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<SalesIssueDetail> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
