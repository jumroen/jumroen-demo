package demo.jumroen.myapp.wh;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.om.SalesIssue;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.wh.ProductSerial")
@Entity
@Table(name = "ProductSerial")
public class ProductSerial {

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

    @Column(name = "createdDate")
    private Date createdDate;

    @Column(name = "modifiedDate")
    private Date modifiedDate;

    @Column(name = "activeStatus")
    private Integer activeStatus;

    @Column(name = "purchaseReceiveStatus")
    private Integer purchaseReceiveStatus;

    @Column(name = "purchaseReceiveReturnStatus")
    private Integer purchaseReceiveReturnStatus;

    @Column(name = "salesIssueStatus")
    private Integer salesIssueStatus;

    @Column(name = "salesReturnReceiveStatus")
    private Integer salesReturnReceiveStatus;

    @Column(name = "serialNumber")
    private String serialNumber;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "productObjectId")
    private Product product;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "branchObjectId")
    private AnalysisCode branch;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouseObjectId")
    private Warehouse warehouse;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "inventoryObjectId")
    private Inventory inventory;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesIssueObjectId")
    private SalesIssue salesIssue;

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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public Integer getPurchaseReceiveStatus() {
        return purchaseReceiveStatus;
    }

    public void setPurchaseReceiveStatus(Integer purchaseReceiveStatus) {
        this.purchaseReceiveStatus = purchaseReceiveStatus;
    }

    public Integer getPurchaseReceiveReturnStatus() {
        return purchaseReceiveReturnStatus;
    }

    public void setPurchaseReceiveReturnStatus(Integer purchaseReceiveReturnStatus) {
        this.purchaseReceiveReturnStatus = purchaseReceiveReturnStatus;
    }

    public Integer getSalesIssueStatus() {
        return salesIssueStatus;
    }

    public void setSalesIssueStatus(Integer salesIssueStatus) {
        this.salesIssueStatus = salesIssueStatus;
    }

    public Integer getSalesReturnReceiveStatus() {
        return salesReturnReceiveStatus;
    }

    public void setSalesReturnReceiveStatus(Integer salesReturnReceiveStatus) {
        this.salesReturnReceiveStatus = salesReturnReceiveStatus;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public AnalysisCode getBranch() {
        return branch;
    }

    public void setBranch(AnalysisCode branch) {
        this.branch = branch;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public SalesIssue getSalesIssue() {
        return salesIssue;
    }

    public void setSalesIssue(SalesIssue salesIssue) {
        this.salesIssue = salesIssue;
    }

}
