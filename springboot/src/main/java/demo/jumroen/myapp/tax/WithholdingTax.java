package demo.jumroen.myapp.tax;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gl.AnalysisCode;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.tax.WithholdingTax")
@Entity
@Table(name = "WithholdingTax")
public class WithholdingTax {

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

    @Column(name = "type")
    private String type;

    @Column(name = "description")
    private String description;

    @Column(name = "rate")
    private Double rate;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountCodeReceivableObjectId")
    private AnalysisCode accountCodeReceivable;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountCodePayableObjectId")
    private AnalysisCode accountCodePayable;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public AnalysisCode getAccountCodeReceivable() {
        return accountCodeReceivable;
    }

    public void setAccountCodeReceivable(AnalysisCode accountCodeReceivable) {
        this.accountCodeReceivable = accountCodeReceivable;
    }

    public AnalysisCode getAccountCodePayable() {
        return accountCodePayable;
    }

    public void setAccountCodePayable(AnalysisCode accountCodePayable) {
        this.accountCodePayable = accountCodePayable;
    }

}
