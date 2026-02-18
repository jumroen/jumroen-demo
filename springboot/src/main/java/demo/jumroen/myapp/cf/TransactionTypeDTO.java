package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for TransactionType.
 */
public class TransactionTypeDTO {

    private String objectId;
    private Integer sequenceNo;
    private String transactionId;
    private String description;
    private Integer enableStatus;
    private Integer systemStatus;
    private Integer manualEntryStatus;


    private String companyObjectId;
    private String companyId;
    private String transactionSourceObjectId;
    private String transactionSourceId;


    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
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

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public Integer getSystemStatus() {
        return systemStatus;
    }

    public void setSystemStatus(Integer systemStatus) {
        this.systemStatus = systemStatus;
    }

    public Integer getManualEntryStatus() {
        return manualEntryStatus;
    }

    public void setManualEntryStatus(Integer manualEntryStatus) {
        this.manualEntryStatus = manualEntryStatus;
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

    public String getTransactionSourceObjectId() {
        return transactionSourceObjectId;
    }

    public void setTransactionSourceObjectId(String transactionSourceObjectId) {
        this.transactionSourceObjectId = transactionSourceObjectId;
    }

    public String getTransactionSourceId() {
        return transactionSourceId;
    }

    public void setTransactionSourceId(String transactionSourceId) {
        this.transactionSourceId = transactionSourceId;
    }

}
