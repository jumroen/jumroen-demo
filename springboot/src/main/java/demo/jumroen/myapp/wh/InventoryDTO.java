package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for Inventory.
 */
public class InventoryDTO {

    private String objectId;
    private String transactionId;
    private String description;
    private Date createdDate;
    private Date modifiedDate;
    private Integer activeStatus;
    private Double onHandQuantity;
    private Double allocatedQuantity;
    private Double availableQuantity;
    private Double onOrderQuantity;

    private Set<ProductSerialDTO> productSerials = new HashSet<>();

    private String companyObjectId;
    private String companyId;
    private String warehouseObjectId;
    private String warehouseId;
    private String productObjectId;
    private String productId;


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

    public Set<ProductSerialDTO> getProductSerials() {
        return productSerials;
    }

    public void setProductSerials(Set<ProductSerialDTO> productSerials) {
        this.productSerials = productSerials;
    }

    public String getCompanyObjectId() {
        return companyObjectId;
    }

    public void setCompanyObjectId(String companyObjectId) {
        this.companyObjectId = companyObjectId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getWarehouseObjectId() {
        return warehouseObjectId;
    }

    public void setWarehouseObjectId(String warehouseObjectId) {
        this.warehouseObjectId = warehouseObjectId;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getProductObjectId() {
        return productObjectId;
    }

    public void setProductObjectId(String productObjectId) {
        this.productObjectId = productObjectId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

}
