package demo.jumroen.myapp.wh;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductBalanceRepository extends JpaRepository<ProductBalance, String> {

    @Query("SELECT s FROM ProductBalance s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<ProductBalance> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM ProductBalance si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<ProductBalance> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM ProductBalance si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<ProductBalance> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
