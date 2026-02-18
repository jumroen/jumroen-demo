package demo.jumroen.myapp.om;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.cf.ContactPerson;
import demo.jumroen.myapp.cf.SalesPerson;
import demo.jumroen.myapp.cf.SalesTeam;
import demo.jumroen.myapp.cf.TransactionSource;
import demo.jumroen.myapp.cf.TransactionType;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.wf.WorkflowTransaction;
import demo.jumroen.myapp.wh.Warehouse;

import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.om.SalesIssue")
@Entity
@Table(name = "SalesIssue")
public class SalesIssue {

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

    @Column(name = "entryDate")
    private Date entryDate;

    @Column(name = "modifiedDate")
    private Date modifiedDate;

    @Column(name = "transactionDate")
    private Date transactionDate;

    @Column(name = "description")
    private String description;

    @Column(name = "remark")
    private String remark;

    @Column(name = "noVatTransactionStatus")
    private Integer noVatTransactionStatus;

    @Column(name = "manualCalculateStatus")
    private Integer manualCalculateStatus;

    @Column(name = "vatIncludedType")
    private Integer vatIncludedType;

    @Column(name = "addressShipTo")
    private String addressShipTo;

    @Column(name = "externalId")
    private String externalId;

    @Column(name = "addressInvoice")
    private String addressInvoice;

    @Column(name = "accountName")
    private String accountName;

    @Column(name = "accountEmail")
    private String accountEmail;

    @Column(name = "accountWebsite")
    private String accountWebsite;

    @Column(name = "accountPhoneNo")
    private String accountPhoneNo;

    @Column(name = "accountFaxNo")
    private String accountFaxNo;

    @Column(name = "accountContactName")
    private String accountContactName;

    @Column(name = "accountContactPhoneNo")
    private String accountContactPhoneNo;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "totalProductAmountNoVat")
    private Double totalProductAmountNoVat;

    @Column(name = "totalProductAmountWithVat")
    private Double totalProductAmountWithVat;

    @Column(name = "masterDiscountAmount")
    private Double masterDiscountAmount;

    @Column(name = "totalDiscountAmount")
    private Double totalDiscountAmount;

    @Column(name = "totalTransportationAmount")
    private Double totalTransportationAmount;

    @Column(name = "totalTransportationAmount2")
    private Double totalTransportationAmount2;

    @Column(name = "totalVatAmount")
    private Double totalVatAmount;

    @Column(name = "subTotalAmount")
    private Double subTotalAmount;

    @Column(name = "netTotalAmount")
    private Double netTotalAmount;

    @Column(name = "totalAmount")
    private Double totalAmount;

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
    @JoinColumn(name = "assignedToSalesTeamObjectId")
    private SalesTeam assignedToSalesTeam;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "assignedToSalesPersonObjectId")
    private SalesPerson assignedToSalesPerson;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountObjectId")
    private Account account;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "contactPersonObjectId")
    private ContactPerson contactPerson;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "workflowTransactionObjectId")
    private WorkflowTransaction workflowTransaction;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "fromWarehouseObjectId")
    private Warehouse fromWarehouse;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "transactionSourceObjectId")
    private TransactionSource transactionSource;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "transactionTypeObjectId")
    private TransactionType transactionType;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "vatObjectId")
    private Vat vat;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "paymentMethodObjectId")
    private MasterItem paymentMethod;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "paymentTermObjectId")
    private MasterItem paymentTerm;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSet;

    @OneToMany(mappedBy = "salesIssue", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<SalesIssueDetail> salesIssueDetails = new HashSet<>();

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getNoVatTransactionStatus() {
        return noVatTransactionStatus;
    }

    public void setNoVatTransactionStatus(Integer noVatTransactionStatus) {
        this.noVatTransactionStatus = noVatTransactionStatus;
    }

    public Integer getManualCalculateStatus() {
        return manualCalculateStatus;
    }

    public void setManualCalculateStatus(Integer manualCalculateStatus) {
        this.manualCalculateStatus = manualCalculateStatus;
    }

    public Integer getVatIncludedType() {
        return vatIncludedType;
    }

    public void setVatIncludedType(Integer vatIncludedType) {
        this.vatIncludedType = vatIncludedType;
    }

    public String getAddressShipTo() {
        return addressShipTo;
    }

    public void setAddressShipTo(String addressShipTo) {
        this.addressShipTo = addressShipTo;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getAddressInvoice() {
        return addressInvoice;
    }

    public void setAddressInvoice(String addressInvoice) {
        this.addressInvoice = addressInvoice;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountEmail() {
        return accountEmail;
    }

    public void setAccountEmail(String accountEmail) {
        this.accountEmail = accountEmail;
    }

    public String getAccountWebsite() {
        return accountWebsite;
    }

    public void setAccountWebsite(String accountWebsite) {
        this.accountWebsite = accountWebsite;
    }

    public String getAccountPhoneNo() {
        return accountPhoneNo;
    }

    public void setAccountPhoneNo(String accountPhoneNo) {
        this.accountPhoneNo = accountPhoneNo;
    }

    public String getAccountFaxNo() {
        return accountFaxNo;
    }

    public void setAccountFaxNo(String accountFaxNo) {
        this.accountFaxNo = accountFaxNo;
    }

    public String getAccountContactName() {
        return accountContactName;
    }

    public void setAccountContactName(String accountContactName) {
        this.accountContactName = accountContactName;
    }

    public String getAccountContactPhoneNo() {
        return accountContactPhoneNo;
    }

    public void setAccountContactPhoneNo(String accountContactPhoneNo) {
        this.accountContactPhoneNo = accountContactPhoneNo;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getTotalProductAmountNoVat() {
        return totalProductAmountNoVat;
    }

    public void setTotalProductAmountNoVat(Double totalProductAmountNoVat) {
        this.totalProductAmountNoVat = totalProductAmountNoVat;
    }

    public Double getTotalProductAmountWithVat() {
        return totalProductAmountWithVat;
    }

    public void setTotalProductAmountWithVat(Double totalProductAmountWithVat) {
        this.totalProductAmountWithVat = totalProductAmountWithVat;
    }

    public Double getMasterDiscountAmount() {
        return masterDiscountAmount;
    }

    public void setMasterDiscountAmount(Double masterDiscountAmount) {
        this.masterDiscountAmount = masterDiscountAmount;
    }

    public Double getTotalDiscountAmount() {
        return totalDiscountAmount;
    }

    public void setTotalDiscountAmount(Double totalDiscountAmount) {
        this.totalDiscountAmount = totalDiscountAmount;
    }

    public Double getTotalTransportationAmount() {
        return totalTransportationAmount;
    }

    public void setTotalTransportationAmount(Double totalTransportationAmount) {
        this.totalTransportationAmount = totalTransportationAmount;
    }

    public Double getTotalTransportationAmount2() {
        return totalTransportationAmount2;
    }

    public void setTotalTransportationAmount2(Double totalTransportationAmount2) {
        this.totalTransportationAmount2 = totalTransportationAmount2;
    }

    public Double getTotalVatAmount() {
        return totalVatAmount;
    }

    public void setTotalVatAmount(Double totalVatAmount) {
        this.totalVatAmount = totalVatAmount;
    }

    public Double getSubTotalAmount() {
        return subTotalAmount;
    }

    public void setSubTotalAmount(Double subTotalAmount) {
        this.subTotalAmount = subTotalAmount;
    }

    public Double getNetTotalAmount() {
        return netTotalAmount;
    }

    public void setNetTotalAmount(Double netTotalAmount) {
        this.netTotalAmount = netTotalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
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

    public SalesTeam getAssignedToSalesTeam() {
        return assignedToSalesTeam;
    }

    public void setAssignedToSalesTeam(SalesTeam assignedToSalesTeam) {
        this.assignedToSalesTeam = assignedToSalesTeam;
    }

    public SalesPerson getAssignedToSalesPerson() {
        return assignedToSalesPerson;
    }

    public void setAssignedToSalesPerson(SalesPerson assignedToSalesPerson) {
        this.assignedToSalesPerson = assignedToSalesPerson;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public ContactPerson getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(ContactPerson contactPerson) {
        this.contactPerson = contactPerson;
    }

    public WorkflowTransaction getWorkflowTransaction() {
        return workflowTransaction;
    }

    public void setWorkflowTransaction(WorkflowTransaction workflowTransaction) {
        this.workflowTransaction = workflowTransaction;
    }

    public Warehouse getFromWarehouse() {
        return fromWarehouse;
    }

    public void setFromWarehouse(Warehouse fromWarehouse) {
        this.fromWarehouse = fromWarehouse;
    }

    public TransactionSource getTransactionSource() {
        return transactionSource;
    }

    public void setTransactionSource(TransactionSource transactionSource) {
        this.transactionSource = transactionSource;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public Vat getVat() {
        return vat;
    }

    public void setVat(Vat vat) {
        this.vat = vat;
    }

    public MasterItem getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(MasterItem paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public MasterItem getPaymentTerm() {
        return paymentTerm;
    }

    public void setPaymentTerm(MasterItem paymentTerm) {
        this.paymentTerm = paymentTerm;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSet() {
        return postingAnalysisCodeSet;
    }

    public void setPostingAnalysisCodeSet(PostingAnalysisCodeSet postingAnalysisCodeSet) {
        this.postingAnalysisCodeSet = postingAnalysisCodeSet;
    }

    public Set<SalesIssueDetail> getSalesIssueDetails() {
        return salesIssueDetails;
    }

    public void setSalesIssueDetails(Set<SalesIssueDetail> salesIssueDetails) {
        this.salesIssueDetails = salesIssueDetails;
    }

}
