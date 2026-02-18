package demo.jumroen.myapp.tax;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WithholdingTaxRepository extends JpaRepository<WithholdingTax, String> {

    @Query("SELECT s FROM WithholdingTax s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<WithholdingTax> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM WithholdingTax si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<WithholdingTax> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM WithholdingTax si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<WithholdingTax> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
