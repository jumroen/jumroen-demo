package demo.jumroen.myapp.om;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repository for SalesIssue with support for React filter queries
 * 
 * Supported React Filters:
 * - transactionId (like)
 * - entryDate:gte, entryDate:lte (date range)
 * - externalId (like)
 * - accountName (like)
 * - accountContactName (like)
 * - fromWarehouse.transactionId:eq (exact match)
 * - assignedToSalesTeam.transactionId:eq (exact match)
 * - assignedToSalesPerson.transactionId:eq (exact match)
 * - workflowTransaction.currentWorkflowState.transactionId:eq (exact match)
 */
public interface SalesIssueRepository extends JpaRepository<SalesIssue, String> {

    // ========================================
    // Basic Queries
    // ========================================

    @Query("SELECT s FROM SalesIssue s " +
           "WHERE s.company.objectId = :companyObjectId " +
           "AND s.objectId = :objectId")
    Optional<SalesIssue> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT s FROM SalesIssue s " +
           "WHERE s.company.objectId = :companyObjectId " +
           "AND s.transactionId = :transactionId")
    Optional<SalesIssue> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

    // ========================================
    // Count for ID Generation
    // ========================================

    @Query("SELECT COUNT(s) FROM SalesIssue s " +
           "WHERE s.company.objectId = :companyObjectId " +
           "AND s.transactionId LIKE :prefix%")
    long countByTransactionIdPrefix(
        @Param("companyObjectId") String companyObjectId,
        @Param("prefix") String prefix);

    // ========================================
    // Legacy Filter Query (if needed)
    // ========================================

    @Query("SELECT s FROM SalesIssue s " +
           "WHERE s.company.objectId = :companyObjectId " +
           "AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<SalesIssue> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);
}
