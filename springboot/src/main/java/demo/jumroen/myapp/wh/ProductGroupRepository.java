package demo.jumroen.myapp.wh;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductGroupRepository extends JpaRepository<ProductGroup, String> {

    @Query("SELECT s FROM ProductGroup s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<ProductGroup> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM ProductGroup si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<ProductGroup> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM ProductGroup si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<ProductGroup> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

}
