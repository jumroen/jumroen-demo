package demo.jumroen.myapp.gf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.gf.NumberSeries")
@Entity
@Table(name = "NumberSeries")
public class NumberSeries {

    @Id
    @Column(name = "objectId")
    private String objectId;

    @PrePersist
    public void generateId() {
        if (this.objectId == null) {
            this.objectId = UUID.randomUUID().toString().replace("-", "");
        }
    }

    @Column(name = "id")
    private String transactionId;

    @Column(name = "prefix1")
    private String prefix1;

    @Column(name = "prefix2")
    private String prefix2;

    @Column(name = "prefix3")
    private String prefix3;

    @Column(name = "prefix4")
    private String prefix4;

    @Column(name = "prefix5")
    private String prefix5;

    @Column(name = "runningNo")
    private Long runningNo;

    @Column(name = "currentId")
    private String currentId;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getPrefix1() {
        return prefix1;
    }

    public void setPrefix1(String prefix1) {
        this.prefix1 = prefix1;
    }

    public String getPrefix2() {
        return prefix2;
    }

    public void setPrefix2(String prefix2) {
        this.prefix2 = prefix2;
    }

    public String getPrefix3() {
        return prefix3;
    }

    public void setPrefix3(String prefix3) {
        this.prefix3 = prefix3;
    }

    public String getPrefix4() {
        return prefix4;
    }

    public void setPrefix4(String prefix4) {
        this.prefix4 = prefix4;
    }

    public String getPrefix5() {
        return prefix5;
    }

    public void setPrefix5(String prefix5) {
        this.prefix5 = prefix5;
    }

    public Long getRunningNo() {
        return runningNo;
    }

    public void setRunningNo(Long runningNo) {
        this.runningNo = runningNo;
    }

    public String getCurrentId() {
        return currentId;
    }

    public void setCurrentId(String currentId) {
        this.currentId = currentId;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

}
