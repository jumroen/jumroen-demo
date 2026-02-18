package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for Warehouse.
 */
public class WarehouseDTO {

    private String objectId;
    private String transactionId;
    private String description;
    private String address;
    private Integer activeStatus;
    private Integer noVatTransactionStatus;
    private Date createdDate;
    private Date modifiedDate;


    private String companyObjectId;
    private String companyId;
    private String branchObjectId;
    private String branchId;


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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public Integer getNoVatTransactionStatus() {
        return noVatTransactionStatus;
    }

    public void setNoVatTransactionStatus(Integer noVatTransactionStatus) {
        this.noVatTransactionStatus = noVatTransactionStatus;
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

    public String getBranchObjectId() {
        return branchObjectId;
    }

    public void setBranchObjectId(String branchObjectId) {
        this.branchObjectId = branchObjectId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

}
