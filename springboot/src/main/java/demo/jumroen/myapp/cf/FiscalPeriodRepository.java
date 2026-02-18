package demo.jumroen.myapp.cf;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FiscalPeriodRepository extends JpaRepository<FiscalPeriod, String> {

    @Query("SELECT s FROM FiscalPeriod s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<FiscalPeriod> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM FiscalPeriod si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<FiscalPeriod> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM FiscalPeriod si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<FiscalPeriod> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
