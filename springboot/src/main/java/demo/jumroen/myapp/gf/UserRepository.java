package demo.jumroen.myapp.gf;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, String> {

    @Query("SELECT s FROM User s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<User> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM User si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<User> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM User si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<User> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

    @Query("SELECT si FROM User si WHERE si.transactionId = :transactionId")
    Optional<User> findByUserName(
        @Param("transactionId") String userName);
    
}
