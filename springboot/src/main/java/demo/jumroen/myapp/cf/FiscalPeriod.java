package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.FiscalPeriod")
@Entity
@Table(name = "FiscalPeriod")
public class FiscalPeriod {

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

    @Column(name = "firstPeriodStatus")
    private Integer firstPeriodStatus;

    @Column(name = "lastPeriodStatus")
    private Integer lastPeriodStatus;

    @Column(name = "startDate")
    private Date startDate;

    @Column(name = "endDate")
    private Date endDate;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "fiscalYearObjectId")
    private FiscalYear fiscalYear;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "previousFiscalPeriodObjectId")
    private FiscalPeriod previousFiscalPeriod;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "nextFiscalPeriodObjectId")
    private FiscalPeriod nextFiscalPeriod;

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

    public Integer getFirstPeriodStatus() {
        return firstPeriodStatus;
    }

    public void setFirstPeriodStatus(Integer firstPeriodStatus) {
        this.firstPeriodStatus = firstPeriodStatus;
    }

    public Integer getLastPeriodStatus() {
        return lastPeriodStatus;
    }

    public void setLastPeriodStatus(Integer lastPeriodStatus) {
        this.lastPeriodStatus = lastPeriodStatus;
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

    public FiscalYear getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(FiscalYear fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public FiscalPeriod getPreviousFiscalPeriod() {
        return previousFiscalPeriod;
    }

    public void setPreviousFiscalPeriod(FiscalPeriod previousFiscalPeriod) {
        this.previousFiscalPeriod = previousFiscalPeriod;
    }

    public FiscalPeriod getNextFiscalPeriod() {
        return nextFiscalPeriod;
    }

    public void setNextFiscalPeriod(FiscalPeriod nextFiscalPeriod) {
        this.nextFiscalPeriod = nextFiscalPeriod;
    }

}
