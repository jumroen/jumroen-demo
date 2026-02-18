package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.gf.User;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.SalesPerson")
@Entity
@Table(name = "SalesPerson")
public class SalesPerson {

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

    @Column(name = "defaultSalesPersonStatus")
    private Integer defaultSalesPersonStatus;

    @Column(name = "enableStatus")
    private Integer enableStatus;

    @Column(name = "teamAdminStatus")
    private Integer teamAdminStatus;

    @Column(name = "teamLeadStatus")
    private Integer teamLeadStatus;

    @Column(name = "visibleStatus")
    private Integer visibleStatus;

    @Column(name = "productPriceLevel")
    private Integer productPriceLevel;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesTeamObjectId")
    private SalesTeam salesTeam;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "userObjectId")
    private User user;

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

    public Integer getDefaultSalesPersonStatus() {
        return defaultSalesPersonStatus;
    }

    public void setDefaultSalesPersonStatus(Integer defaultSalesPersonStatus) {
        this.defaultSalesPersonStatus = defaultSalesPersonStatus;
    }

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public Integer getTeamAdminStatus() {
        return teamAdminStatus;
    }

    public void setTeamAdminStatus(Integer teamAdminStatus) {
        this.teamAdminStatus = teamAdminStatus;
    }

    public Integer getTeamLeadStatus() {
        return teamLeadStatus;
    }

    public void setTeamLeadStatus(Integer teamLeadStatus) {
        this.teamLeadStatus = teamLeadStatus;
    }

    public Integer getVisibleStatus() {
        return visibleStatus;
    }

    public void setVisibleStatus(Integer visibleStatus) {
        this.visibleStatus = visibleStatus;
    }

    public Integer getProductPriceLevel() {
        return productPriceLevel;
    }

    public void setProductPriceLevel(Integer productPriceLevel) {
        this.productPriceLevel = productPriceLevel;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public SalesTeam getSalesTeam() {
        return salesTeam;
    }

    public void setSalesTeam(SalesTeam salesTeam) {
        this.salesTeam = salesTeam;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
