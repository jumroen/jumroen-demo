package demo.jumroen.myapp.tax;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VatDocumentRepository extends JpaRepository<VatDocument, String> {

    @Query("SELECT s FROM VatDocument s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<VatDocument> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM VatDocument si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<VatDocument> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM VatDocument si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<VatDocument> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
