package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;
import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.FiscalYear")
@Entity
@Table(name = "FiscalYear")
public class FiscalYear {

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

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private Integer status;

    @Column(name = "startDate")
    private Date startDate;

    @Column(name = "endDate")
    private Date endDate;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "previousFiscalYearObjectId")
    private FiscalYear previousFiscalYear;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "nextFiscalYearObjectId")
    private FiscalYear nextFiscalYear;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "firstFiscalPeriodObjectId")
    private FiscalPeriod firstFiscalPeriod;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "LastFiscalPeriodObjectId")
    private FiscalPeriod lastFiscalPeriod;

    @OneToMany(mappedBy = "fiscalYear", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<FiscalPeriod> fiscalPeriods = new HashSet<>();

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public FiscalYear getPreviousFiscalYear() {
        return previousFiscalYear;
    }

    public void setPreviousFiscalYear(FiscalYear previousFiscalYear) {
        this.previousFiscalYear = previousFiscalYear;
    }

    public FiscalYear getNextFiscalYear() {
        return nextFiscalYear;
    }

    public void setNextFiscalYear(FiscalYear nextFiscalYear) {
        this.nextFiscalYear = nextFiscalYear;
    }

    public FiscalPeriod getFirstFiscalPeriod() {
        return firstFiscalPeriod;
    }

    public void setFirstFiscalPeriod(FiscalPeriod firstFiscalPeriod) {
        this.firstFiscalPeriod = firstFiscalPeriod;
    }

    public FiscalPeriod getLastFiscalPeriod() {
        return lastFiscalPeriod;
    }

    public void setLastFiscalPeriod(FiscalPeriod lastFiscalPeriod) {
        this.lastFiscalPeriod = lastFiscalPeriod;
    }

    public Set<FiscalPeriod> getFiscalPeriods() {
        return fiscalPeriods;
    }

    public void setFiscalPeriods(Set<FiscalPeriod> fiscalPeriods) {
        this.fiscalPeriods = fiscalPeriods;
    }

}
