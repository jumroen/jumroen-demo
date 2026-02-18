package demo.jumroen.myapp.wh;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductSerialRepository extends JpaRepository<ProductSerial, String> {

    @Query("SELECT s FROM ProductSerial s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<ProductSerial> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM ProductSerial si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<ProductSerial> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM ProductSerial si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<ProductSerial> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
