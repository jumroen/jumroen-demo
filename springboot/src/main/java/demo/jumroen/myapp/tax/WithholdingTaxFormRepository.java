package demo.jumroen.myapp.tax;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WithholdingTaxFormRepository extends JpaRepository<WithholdingTaxForm, String> {

    @Query("SELECT s FROM WithholdingTaxForm s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<WithholdingTaxForm> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM WithholdingTaxForm si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<WithholdingTaxForm> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM WithholdingTaxForm si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<WithholdingTaxForm> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
