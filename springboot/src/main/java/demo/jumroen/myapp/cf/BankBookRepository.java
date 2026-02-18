package demo.jumroen.myapp.cf;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BankBookRepository extends JpaRepository<BankBook, String> {

    @Query("SELECT s FROM BankBook s " +
           "WHERE s.company.objectId = :companyObjectId " +
           " AND (:transactionId IS NULL OR s.transactionId LIKE %:transactionId%) ")
    Page<BankBook> findByFilters(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId,
        Pageable pageable);

    @Query("SELECT si FROM BankBook si WHERE si.company.objectId = :companyObjectId AND si.objectId = :objectId")
    Optional<BankBook> findByObjectId(
        @Param("companyObjectId") String companyObjectId,
        @Param("objectId") String objectId);

    @Query("SELECT si FROM BankBook si WHERE si.company.objectId = :companyObjectId AND si.transactionId = :transactionId")
    Optional<BankBook> findByTransactionId(
        @Param("companyObjectId") String companyObjectId,
        @Param("transactionId") String transactionId);

    @Query("SELECT e FROM BankBook e WHERE e.company.objectId = :companyObjectId " +
           "AND (:keyword IS NULL OR :keyword = '' " +
           "OR e.transactionId LIKE %:keyword% OR e.bankBookName LIKE %:keyword%) " +
           "ORDER BY e.transactionId ASC")
    Page<BankBook> lookup(
        @Param("companyObjectId") String companyObjectId,
        @Param("keyword") String keyword,
        Pageable pageable);

}
