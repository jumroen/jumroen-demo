package demo.jumroen.myapp.cf;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FiscalYearRepository extends JpaRepository<FiscalYear, String> {

    @Query("SELECT s FROM FiscalYear s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<FiscalYear> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM FiscalYear si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<FiscalYear> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM FiscalYear si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<FiscalYear> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
