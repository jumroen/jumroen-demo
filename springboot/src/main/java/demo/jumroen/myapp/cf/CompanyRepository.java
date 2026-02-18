package demo.jumroen.myapp.cf;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CompanyRepository extends JpaRepository<Company, String> {

    @Query("SELECT s FROM Company s " +
           "WHERE (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<Company> findByFilters(
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM Company si WHERE si.objectId = :objectId")
    Optional<Company> findByObjectId(
        @Param("objectId") String objectId);

    @Query("SELECT si FROM Company si WHERE si.transactionId = :transactionId")
    Optional<Company> findByTransactionId(
        @Param("transactionId") String transactionId);

}
