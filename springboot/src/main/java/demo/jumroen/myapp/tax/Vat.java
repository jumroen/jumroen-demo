package demo.jumroen.myapp.tax;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gl.AnalysisCode;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.tax.Vat")
@Entity
@Table(name = "Vat")
public class Vat {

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

    @Column(name = "rate")
    private Double rate;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountCodeObjectId")
    private AnalysisCode accountCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "purchaseVatRefundAccountCodeObjectId")
    private AnalysisCode purchaseVatRefundAccountCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "purchaseVatNotRefundAccountCodeObjectId")
    private AnalysisCode purchaseVatNotRefundAccountCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "sellVatAccountCodeObjectId")
    private AnalysisCode sellVatAccountCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "sellVatSuspendAccountCodeObjectId")
    private AnalysisCode sellVatSuspendAccountCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "purchaseVatSuspendAccountCodeObjectId")
    private AnalysisCode purchaseVatSuspendAccountCode;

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

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AnalysisCode getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(AnalysisCode accountCode) {
        this.accountCode = accountCode;
    }

    public AnalysisCode getPurchaseVatRefundAccountCode() {
        return purchaseVatRefundAccountCode;
    }

    public void setPurchaseVatRefundAccountCode(AnalysisCode purchaseVatRefundAccountCode) {
        this.purchaseVatRefundAccountCode = purchaseVatRefundAccountCode;
    }

    public AnalysisCode getPurchaseVatNotRefundAccountCode() {
        return purchaseVatNotRefundAccountCode;
    }

    public void setPurchaseVatNotRefundAccountCode(AnalysisCode purchaseVatNotRefundAccountCode) {
        this.purchaseVatNotRefundAccountCode = purchaseVatNotRefundAccountCode;
    }

    public AnalysisCode getSellVatAccountCode() {
        return sellVatAccountCode;
    }

    public void setSellVatAccountCode(AnalysisCode sellVatAccountCode) {
        this.sellVatAccountCode = sellVatAccountCode;
    }

    public AnalysisCode getSellVatSuspendAccountCode() {
        return sellVatSuspendAccountCode;
    }

    public void setSellVatSuspendAccountCode(AnalysisCode sellVatSuspendAccountCode) {
        this.sellVatSuspendAccountCode = sellVatSuspendAccountCode;
    }

    public AnalysisCode getPurchaseVatSuspendAccountCode() {
        return purchaseVatSuspendAccountCode;
    }

    public void setPurchaseVatSuspendAccountCode(AnalysisCode purchaseVatSuspendAccountCode) {
        this.purchaseVatSuspendAccountCode = purchaseVatSuspendAccountCode;
    }

}
