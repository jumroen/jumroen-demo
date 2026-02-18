package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.gf.MasterItem;

import java.util.Date;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.ContactPerson")
@Entity
@Table(name = "ContactPerson")
public class ContactPerson {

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

    @Column(name = "firstName")
    private String firstName;

    @Column(name = "lastName")
    private String lastName;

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

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "namePrefixObjectId")
    private MasterItem namePrefix;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "accountObjectId")
    private Account account;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "assignedSalesTeamObjectId")
    private SalesTeam assignedSalesTeam;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "assignedSalesPersonObjectId")
    private SalesPerson assignedSalesPerson;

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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public MasterItem getNamePrefix() {
        return namePrefix;
    }

    public void setNamePrefix(MasterItem namePrefix) {
        this.namePrefix = namePrefix;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public SalesTeam getAssignedSalesTeam() {
        return assignedSalesTeam;
    }

    public void setAssignedSalesTeam(SalesTeam assignedSalesTeam) {
        this.assignedSalesTeam = assignedSalesTeam;
    }

    public SalesPerson getAssignedSalesPerson() {
        return assignedSalesPerson;
    }

    public void setAssignedSalesPerson(SalesPerson assignedSalesPerson) {
        this.assignedSalesPerson = assignedSalesPerson;
    }

}
