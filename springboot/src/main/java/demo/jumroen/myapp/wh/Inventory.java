package demo.jumroen.myapp.wh;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;

import java.util.Date;
import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.wh.Inventory")
@Entity
@Table(name = "Inventory")
public class Inventory {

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

    @Column(name = "onHandQuantity")
    private Double onHandQuantity;

    @Column(name = "allocatedQuantity")
    private Double allocatedQuantity;

    @Column(name = "availableQuantity")
    private Double availableQuantity;

    @Column(name = "onOrderQuantity")
    private Double onOrderQuantity;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouseObjectId")
    private Warehouse warehouse;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "productObjectId")
    private Product product;

    @OneToMany(mappedBy = "inventory", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<ProductSerial> productSerials = new HashSet<>();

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

    public Double getOnHandQuantity() {
        return onHandQuantity;
    }

    public void setOnHandQuantity(Double onHandQuantity) {
        this.onHandQuantity = onHandQuantity;
    }

    public Double getAllocatedQuantity() {
        return allocatedQuantity;
    }

    public void setAllocatedQuantity(Double allocatedQuantity) {
        this.allocatedQuantity = allocatedQuantity;
    }

    public Double getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Double availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public Double getOnOrderQuantity() {
        return onOrderQuantity;
    }

    public void setOnOrderQuantity(Double onOrderQuantity) {
        this.onOrderQuantity = onOrderQuantity;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Set<ProductSerial> getProductSerials() {
        return productSerials;
    }

    public void setProductSerials(Set<ProductSerial> productSerials) {
        this.productSerials = productSerials;
    }

}
