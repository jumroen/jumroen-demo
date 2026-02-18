package demo.jumroen.myapp.tax;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.wf.WorkflowTransaction;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.tax.VatDocument")
@Entity
@Table(name = "VatDocument")
public class VatDocument {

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

    @Column(name = "journalId")
    private String journalId;

    @Column(name = "externalId")
    private String externalId;

    @Column(name = "taxId")
    private String taxId;

    @Column(name = "entryDate")
    private Date entryDate;

    @Column(name = "modifiedDate")
    private Date modifiedDate;

    @Column(name = "transactionDate")
    private Date transactionDate;

    @Column(name = "documentDate")
    private Date documentDate;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "vatType")
    private Integer vatType;

    @Column(name = "vatRefundable")
    private Integer vatRefundable;

    @Column(name = "transactionAmount")
    private Double transactionAmount;

    @Column(name = "vatRate")
    private Double vatRate;

    @Column(name = "vatAmount")
    private Double vatAmount;

    @Column(name = "baseAmount")
    private Double baseAmount;

    @Column(name = "averageRate")
    private Double averageRate;

    @Column(name = "averageAmount")
    private Double averageAmount;

    @Column(name = "description")
    private String description;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "branchObjectId")
    private AnalysisCode branch;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "enteredUserObjectId")
    private User enteredUser;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "workflowTransactionObjectId")
    private WorkflowTransaction workflowTransaction;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "vatObjectId")
    private Vat vat;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountObjectId")
    private Account account;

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

    public String getJournalId() {
        return journalId;
    }

    public void setJournalId(String journalId) {
        this.journalId = journalId;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Date getDocumentDate() {
        return documentDate;
    }

    public void setDocumentDate(Date documentDate) {
        this.documentDate = documentDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getVatType() {
        return vatType;
    }

    public void setVatType(Integer vatType) {
        this.vatType = vatType;
    }

    public Integer getVatRefundable() {
        return vatRefundable;
    }

    public void setVatRefundable(Integer vatRefundable) {
        this.vatRefundable = vatRefundable;
    }

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public Double getVatRate() {
        return vatRate;
    }

    public void setVatRate(Double vatRate) {
        this.vatRate = vatRate;
    }

    public Double getVatAmount() {
        return vatAmount;
    }

    public void setVatAmount(Double vatAmount) {
        this.vatAmount = vatAmount;
    }

    public Double getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(Double baseAmount) {
        this.baseAmount = baseAmount;
    }

    public Double getAverageRate() {
        return averageRate;
    }

    public void setAverageRate(Double averageRate) {
        this.averageRate = averageRate;
    }

    public Double getAverageAmount() {
        return averageAmount;
    }

    public void setAverageAmount(Double averageAmount) {
        this.averageAmount = averageAmount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AnalysisCode getBranch() {
        return branch;
    }

    public void setBranch(AnalysisCode branch) {
        this.branch = branch;
    }

    public User getEnteredUser() {
        return enteredUser;
    }

    public void setEnteredUser(User enteredUser) {
        this.enteredUser = enteredUser;
    }

    public WorkflowTransaction getWorkflowTransaction() {
        return workflowTransaction;
    }

    public void setWorkflowTransaction(WorkflowTransaction workflowTransaction) {
        this.workflowTransaction = workflowTransaction;
    }

    public Vat getVat() {
        return vat;
    }

    public void setVat(Vat vat) {
        this.vat = vat;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

}
