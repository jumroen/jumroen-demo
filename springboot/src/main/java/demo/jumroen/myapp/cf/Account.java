package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;

import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.Account")
@Entity
@Table(name = "Account")
public class Account {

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

    @Column(name = "enableStatus")
    private Integer enableStatus;

    @Column(name = "accountName")
    private String accountName;

    @Column(name = "registrationId")
    private String registrationId;

    @Column(name = "taxId")
    private String taxId;

    @Column(name = "phone")
    private String phone;

    @Column(name = "mobile")
    private String mobile;

    @Column(name = "fax")
    private String fax;

    @Column(name = "email")
    private String email;

    @Column(name = "webSite")
    private String webSite;

    @Column(name = "contactAddress")
    private String contactAddress;

    @Column(name = "invoiceAddress")
    private String invoiceAddress;

    @Column(name = "shipToAddress")
    private String shipToAddress;

    @Column(name = "address1")
    private String address1;

    @Column(name = "address2")
    private String address2;

    @Column(name = "postalCode")
    private String postalCode;

    @Column(name = "province")
    private String province;

    @Column(name = "country")
    private String country;

    @Column(name = "purchaseVatIncludedType")
    private Integer purchaseVatIncludedType;

    @Column(name = "sellVatIncludedType")
    private Integer sellVatIncludedType;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountGroupObjectId")
    private AccountGroup accountGroup;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesTeamObjectId")
    private SalesTeam salesTeam;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesPersonObjectId")
    private SalesPerson salesPerson;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "industryObjectId")
    private MasterItem industry;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "leadSourceObjectId")
    private MasterItem leadSource;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSet;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<ContactPerson> contacts = new HashSet<>();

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

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebSite() {
        return webSite;
    }

    public void setWebSite(String webSite) {
        this.webSite = webSite;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getInvoiceAddress() {
        return invoiceAddress;
    }

    public void setInvoiceAddress(String invoiceAddress) {
        this.invoiceAddress = invoiceAddress;
    }

    public String getShipToAddress() {
        return shipToAddress;
    }

    public void setShipToAddress(String shipToAddress) {
        this.shipToAddress = shipToAddress;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Integer getPurchaseVatIncludedType() {
        return purchaseVatIncludedType;
    }

    public void setPurchaseVatIncludedType(Integer purchaseVatIncludedType) {
        this.purchaseVatIncludedType = purchaseVatIncludedType;
    }

    public Integer getSellVatIncludedType() {
        return sellVatIncludedType;
    }

    public void setSellVatIncludedType(Integer sellVatIncludedType) {
        this.sellVatIncludedType = sellVatIncludedType;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AccountGroup getAccountGroup() {
        return accountGroup;
    }

    public void setAccountGroup(AccountGroup accountGroup) {
        this.accountGroup = accountGroup;
    }

    public SalesTeam getSalesTeam() {
        return salesTeam;
    }

    public void setSalesTeam(SalesTeam salesTeam) {
        this.salesTeam = salesTeam;
    }

    public SalesPerson getSalesPerson() {
        return salesPerson;
    }

    public void setSalesPerson(SalesPerson salesPerson) {
        this.salesPerson = salesPerson;
    }

    public MasterItem getIndustry() {
        return industry;
    }

    public void setIndustry(MasterItem industry) {
        this.industry = industry;
    }

    public MasterItem getLeadSource() {
        return leadSource;
    }

    public void setLeadSource(MasterItem leadSource) {
        this.leadSource = leadSource;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSet() {
        return postingAnalysisCodeSet;
    }

    public void setPostingAnalysisCodeSet(PostingAnalysisCodeSet postingAnalysisCodeSet) {
        this.postingAnalysisCodeSet = postingAnalysisCodeSet;
    }

    public Set<ContactPerson> getContacts() {
        return contacts;
    }

    public void setContacts(Set<ContactPerson> contacts) {
        this.contacts = contacts;
    }

}
