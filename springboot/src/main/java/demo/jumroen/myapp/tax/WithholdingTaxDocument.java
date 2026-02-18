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

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.tax.WithholdingTaxDocument")
@Entity
@Table(name = "WithholdingTaxDocument")
public class WithholdingTaxDocument {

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

    @Column(name = "journalId")
    private String journalId;

    @Column(name = "externalId")
    private String externalId;

    @Column(name = "taxId")
    private String taxId;

    @Column(name = "withholdingTaxType")
    private Integer withholdingTaxType;

    @Column(name = "condition0")
    private Integer condition0;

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

    @Column(name = "transactionAmount")
    private Double transactionAmount;

    @Column(name = "withholdingTaxRate")
    private Double withholdingTaxRate;

    @Column(name = "withholdingTaxAmount")
    private Double withholdingTaxAmount;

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
    @JoinColumn(name = "accountObjectId")
    private Account account;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "withholdingTaxObjectId")
    private WithholdingTax withholdingTax;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "withholdingTaxFormObjectId")
    private WithholdingTaxForm withholdingTaxForm;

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

    public Integer getWithholdingTaxType() {
        return withholdingTaxType;
    }

    public void setWithholdingTaxType(Integer withholdingTaxType) {
        this.withholdingTaxType = withholdingTaxType;
    }

    public Integer getCondition0() {
        return condition0;
    }

    public void setCondition0(Integer condition0) {
        this.condition0 = condition0;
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

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public Double getWithholdingTaxRate() {
        return withholdingTaxRate;
    }

    public void setWithholdingTaxRate(Double withholdingTaxRate) {
        this.withholdingTaxRate = withholdingTaxRate;
    }

    public Double getWithholdingTaxAmount() {
        return withholdingTaxAmount;
    }

    public void setWithholdingTaxAmount(Double withholdingTaxAmount) {
        this.withholdingTaxAmount = withholdingTaxAmount;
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

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public WithholdingTax getWithholdingTax() {
        return withholdingTax;
    }

    public void setWithholdingTax(WithholdingTax withholdingTax) {
        this.withholdingTax = withholdingTax;
    }

    public WithholdingTaxForm getWithholdingTaxForm() {
        return withholdingTaxForm;
    }

    public void setWithholdingTaxForm(WithholdingTaxForm withholdingTaxForm) {
        this.withholdingTaxForm = withholdingTaxForm;
    }

}
