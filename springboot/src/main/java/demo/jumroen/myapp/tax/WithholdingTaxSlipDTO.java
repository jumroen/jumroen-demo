package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for WithholdingTaxSlip.
 */
public class WithholdingTaxSlipDTO {

    private String objectId;
    private Integer sequenceNo;
    private String transactionId;
    private String description;
    private Integer status;
    private Date entryDate;
    private Date transactionDate;
    private Date postedDate;


    private String companyObjectId;
    private String companyId;
    private String workflowTransactionObjectId;
    private String workflowTransactionId;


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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Date getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(Date postedDate) {
        this.postedDate = postedDate;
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

    public String getWorkflowTransactionObjectId() {
        return workflowTransactionObjectId;
    }

    public void setWorkflowTransactionObjectId(String workflowTransactionObjectId) {
        this.workflowTransactionObjectId = workflowTransactionObjectId;
    }

    public String getWorkflowTransactionId() {
        return workflowTransactionId;
    }

    public void setWorkflowTransactionId(String workflowTransactionId) {
        this.workflowTransactionId = workflowTransactionId;
    }

}
