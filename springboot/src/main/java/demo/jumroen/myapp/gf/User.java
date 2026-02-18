package demo.jumroen.myapp.gf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gl.AnalysisCode;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.gf.User")
@Entity
@Table(name = "User")
public class User {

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

    @Column(name = "encryptedPW")
    private String encryptedPW;

    @Column(name = "password")
    private String password;

    @Column(name = "salt")
    private String salt;

    @Column(name = "enableStatus")
    private Integer enableStatus;

    @Column(name = "fullName")
    private String fullName;

    @Column(name = "position")
    private String position;

    @Column(name = "email1")
    private String email1;

    @Column(name = "email2")
    private String email2;

    @Column(name = "address1")
    private String address1;

    @Column(name = "address2")
    private String address2;

    @Column(name = "phoneNo")
    private String phoneNo;

    @Column(name = "mobileNo")
    private String mobileNo;

    @Column(name = "useDefaultMenuItemPermissionScheme")
    private Integer useDefaultMenuItemPermissionScheme;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "userGroupObjectId")
    private UserGroup userGroup;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "activeCompanyObjectId")
    private Company activeCompany;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "activeBranchObjectId")
    private AnalysisCode activeBranch;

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

    public String getEncryptedPW() {
        return encryptedPW;
    }

    public void setEncryptedPW(String encryptedPW) {
        this.encryptedPW = encryptedPW;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getEmail1() {
        return email1;
    }

    public void setEmail1(String email1) {
        this.email1 = email1;
    }

    public String getEmail2() {
        return email2;
    }

    public void setEmail2(String email2) {
        this.email2 = email2;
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

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Integer getUseDefaultMenuItemPermissionScheme() {
        return useDefaultMenuItemPermissionScheme;
    }

    public void setUseDefaultMenuItemPermissionScheme(Integer useDefaultMenuItemPermissionScheme) {
        this.useDefaultMenuItemPermissionScheme = useDefaultMenuItemPermissionScheme;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public UserGroup getUserGroup() {
        return userGroup;
    }

    public void setUserGroup(UserGroup userGroup) {
        this.userGroup = userGroup;
    }

    public Company getActiveCompany() {
        return activeCompany;
    }

    public void setActiveCompany(Company activeCompany) {
        this.activeCompany = activeCompany;
    }

    public AnalysisCode getActiveBranch() {
        return activeBranch;
    }

    public void setActiveBranch(AnalysisCode activeBranch) {
        this.activeBranch = activeBranch;
    }

}
