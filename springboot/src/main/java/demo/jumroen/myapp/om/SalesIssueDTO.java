package demo.jumroen.myapp.om;

import java.util.*;
import java.util.Date;

import demo.jumroen.myapp.gl.PostingAnalysisCodeSetDTO;

/**
 * Auto-generated DTO for SalesIssue.
 */
public class SalesIssueDTO {

    private String objectId;
    private String transactionId;
    private Date entryDate;
    private Date modifiedDate;
    private Date transactionDate;
    private String description;
    private String remark;
    private Integer noVatTransactionStatus;
    private Integer manualCalculateStatus;
    private Integer vatIncludedType;
    private String addressShipTo;
    private String externalId;
    private String addressInvoice;
    private String accountName;
    private String accountEmail;
    private String accountWebsite;
    private String accountPhoneNo;
    private String accountFaxNo;
    private String accountContactName;
    private String accountContactPhoneNo;
    private Double amount;
    private Double totalProductAmountNoVat;
    private Double totalProductAmountWithVat;
    private Double masterDiscountAmount;
    private Double totalDiscountAmount;
    private Double totalTransportationAmount;
    private Double totalTransportationAmount2;
    private Double totalVatAmount;
    private Double subTotalAmount;
    private Double netTotalAmount;
    private Double totalAmount;

    private Set<SalesIssueDetailDTO> salesIssueDetails = new HashSet<>();

    private String companyObjectId;
    private String companyId;
    private String branchObjectId;
    private String branchId;
    private String enteredUserObjectId;
    private String enteredUserId;
    private String assignedToSalesTeamObjectId;
    private String assignedToSalesTeamId;
    private String assignedToSalesPersonObjectId;
    private String assignedToSalesPersonId;
    private String accountObjectId;
    private String accountId;
    private String contactPersonObjectId;
    private String contactPersonId;
    private String workflowTransactionObjectId;
    private String workflowTransactionId;
    private String fromWarehouseObjectId;
    private String fromWarehouseId;
    private String transactionSourceObjectId;
    private String transactionSourceId;
    private String transactionTypeObjectId;
    private String transactionTypeId;
    private String vatObjectId;
    private String vatId;
    private double vatRate;
    private String paymentMethodObjectId;
    private String paymentMethodId;
    private String paymentTermObjectId;
    private String paymentTermId;
    private String postingAnalysisCodeSetObjectId;
    private String postingAnalysisCodeSetId;
    private String currentWorkflowStateId;
    
    private PostingAnalysisCodeSetDTO postingAnalysisCodeSet;

    public PostingAnalysisCodeSetDTO getPostingAnalysisCodeSet() {
        return postingAnalysisCodeSet;
    }

    public void setPostingAnalysisCodeSet(PostingAnalysisCodeSetDTO postingAnalysisCodeSet) {
        this.postingAnalysisCodeSet = postingAnalysisCodeSet;
    }
    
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

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getNoVatTransactionStatus() {
        return noVatTransactionStatus;
    }

    public void setNoVatTransactionStatus(Integer noVatTransactionStatus) {
        this.noVatTransactionStatus = noVatTransactionStatus;
    }

    public Integer getManualCalculateStatus() {
        return manualCalculateStatus;
    }

    public void setManualCalculateStatus(Integer manualCalculateStatus) {
        this.manualCalculateStatus = manualCalculateStatus;
    }

    public Integer getVatIncludedType() {
        return vatIncludedType;
    }

    public void setVatIncludedType(Integer vatIncludedType) {
        this.vatIncludedType = vatIncludedType;
    }

    public String getAddressShipTo() {
        return addressShipTo;
    }

    public void setAddressShipTo(String addressShipTo) {
        this.addressShipTo = addressShipTo;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getAddressInvoice() {
        return addressInvoice;
    }

    public void setAddressInvoice(String addressInvoice) {
        this.addressInvoice = addressInvoice;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountEmail() {
        return accountEmail;
    }

    public void setAccountEmail(String accountEmail) {
        this.accountEmail = accountEmail;
    }

    public String getAccountWebsite() {
        return accountWebsite;
    }

    public void setAccountWebsite(String accountWebsite) {
        this.accountWebsite = accountWebsite;
    }

    public String getAccountPhoneNo() {
        return accountPhoneNo;
    }

    public void setAccountPhoneNo(String accountPhoneNo) {
        this.accountPhoneNo = accountPhoneNo;
    }

    public String getAccountFaxNo() {
        return accountFaxNo;
    }

    public void setAccountFaxNo(String accountFaxNo) {
        this.accountFaxNo = accountFaxNo;
    }

    public String getAccountContactName() {
        return accountContactName;
    }

    public void setAccountContactName(String accountContactName) {
        this.accountContactName = accountContactName;
    }

    public String getAccountContactPhoneNo() {
        return accountContactPhoneNo;
    }

    public void setAccountContactPhoneNo(String accountContactPhoneNo) {
        this.accountContactPhoneNo = accountContactPhoneNo;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getTotalProductAmountNoVat() {
        return totalProductAmountNoVat;
    }

    public void setTotalProductAmountNoVat(Double totalProductAmountNoVat) {
        this.totalProductAmountNoVat = totalProductAmountNoVat;
    }

    public Double getTotalProductAmountWithVat() {
        return totalProductAmountWithVat;
    }

    public void setTotalProductAmountWithVat(Double totalProductAmountWithVat) {
        this.totalProductAmountWithVat = totalProductAmountWithVat;
    }

    public Double getMasterDiscountAmount() {
        return masterDiscountAmount;
    }

    public void setMasterDiscountAmount(Double masterDiscountAmount) {
        this.masterDiscountAmount = masterDiscountAmount;
    }

    public Double getTotalDiscountAmount() {
        return totalDiscountAmount;
    }

    public void setTotalDiscountAmount(Double totalDiscountAmount) {
        this.totalDiscountAmount = totalDiscountAmount;
    }

    public Double getTotalTransportationAmount() {
        return totalTransportationAmount;
    }

    public void setTotalTransportationAmount(Double totalTransportationAmount) {
        this.totalTransportationAmount = totalTransportationAmount;
    }

    public Double getTotalTransportationAmount2() {
        return totalTransportationAmount2;
    }

    public void setTotalTransportationAmount2(Double totalTransportationAmount2) {
        this.totalTransportationAmount2 = totalTransportationAmount2;
    }

    public Double getTotalVatAmount() {
        return totalVatAmount;
    }

    public void setTotalVatAmount(Double totalVatAmount) {
        this.totalVatAmount = totalVatAmount;
    }

    public Double getSubTotalAmount() {
        return subTotalAmount;
    }

    public void setSubTotalAmount(Double subTotalAmount) {
        this.subTotalAmount = subTotalAmount;
    }

    public Double getNetTotalAmount() {
        return netTotalAmount;
    }

    public void setNetTotalAmount(Double netTotalAmount) {
        this.netTotalAmount = netTotalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Set<SalesIssueDetailDTO> getSalesIssueDetails() {
        return salesIssueDetails;
    }

    public void setSalesIssueDetails(Set<SalesIssueDetailDTO> salesIssueDetails) {
        this.salesIssueDetails = salesIssueDetails;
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

    public String getEnteredUserObjectId() {
        return enteredUserObjectId;
    }

    public void setEnteredUserObjectId(String enteredUserObjectId) {
        this.enteredUserObjectId = enteredUserObjectId;
    }

    public String getEnteredUserId() {
        return enteredUserId;
    }

    public void setEnteredUserId(String enteredUserId) {
        this.enteredUserId = enteredUserId;
    }

    public String getAssignedToSalesTeamObjectId() {
        return assignedToSalesTeamObjectId;
    }

    public void setAssignedToSalesTeamObjectId(String assignedToSalesTeamObjectId) {
        this.assignedToSalesTeamObjectId = assignedToSalesTeamObjectId;
    }

    public String getAssignedToSalesTeamId() {
        return assignedToSalesTeamId;
    }

    public void setAssignedToSalesTeamId(String assignedToSalesTeamId) {
        this.assignedToSalesTeamId = assignedToSalesTeamId;
    }

    public String getAssignedToSalesPersonObjectId() {
        return assignedToSalesPersonObjectId;
    }

    public void setAssignedToSalesPersonObjectId(String assignedToSalesPersonObjectId) {
        this.assignedToSalesPersonObjectId = assignedToSalesPersonObjectId;
    }

    public String getAssignedToSalesPersonId() {
        return assignedToSalesPersonId;
    }

    public void setAssignedToSalesPersonId(String assignedToSalesPersonId) {
        this.assignedToSalesPersonId = assignedToSalesPersonId;
    }

    public String getAccountObjectId() {
        return accountObjectId;
    }

    public void setAccountObjectId(String accountObjectId) {
        this.accountObjectId = accountObjectId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getContactPersonObjectId() {
        return contactPersonObjectId;
    }

    public void setContactPersonObjectId(String contactPersonObjectId) {
        this.contactPersonObjectId = contactPersonObjectId;
    }

    public String getContactPersonId() {
        return contactPersonId;
    }

    public void setContactPersonId(String contactPersonId) {
        this.contactPersonId = contactPersonId;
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

    public String getFromWarehouseObjectId() {
        return fromWarehouseObjectId;
    }

    public void setFromWarehouseObjectId(String fromWarehouseObjectId) {
        this.fromWarehouseObjectId = fromWarehouseObjectId;
    }

    public String getFromWarehouseId() {
        return fromWarehouseId;
    }

    public void setFromWarehouseId(String fromWarehouseId) {
        this.fromWarehouseId = fromWarehouseId;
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

    public String getTransactionTypeObjectId() {
        return transactionTypeObjectId;
    }

    public void setTransactionTypeObjectId(String transactionTypeObjectId) {
        this.transactionTypeObjectId = transactionTypeObjectId;
    }

    public String getTransactionTypeId() {
        return transactionTypeId;
    }

    public void setTransactionTypeId(String transactionTypeId) {
        this.transactionTypeId = transactionTypeId;
    }

    public String getVatObjectId() {
        return vatObjectId;
    }

    public void setVatObjectId(String vatObjectId) {
        this.vatObjectId = vatObjectId;
    }

    public String getVatId() {
        return vatId;
    }

    public void setVatId(String vatId) {
        this.vatId = vatId;
    }

    public String getPaymentMethodObjectId() {
        return paymentMethodObjectId;
    }

    public void setPaymentMethodObjectId(String paymentMethodObjectId) {
        this.paymentMethodObjectId = paymentMethodObjectId;
    }

    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public String getPaymentTermObjectId() {
        return paymentTermObjectId;
    }

    public void setPaymentTermObjectId(String paymentTermObjectId) {
        this.paymentTermObjectId = paymentTermObjectId;
    }

    public String getPaymentTermId() {
        return paymentTermId;
    }

    public void setPaymentTermId(String paymentTermId) {
        this.paymentTermId = paymentTermId;
    }

    public String getPostingAnalysisCodeSetObjectId() {
        return postingAnalysisCodeSetObjectId;
    }

    public void setPostingAnalysisCodeSetObjectId(String postingAnalysisCodeSetObjectId) {
        this.postingAnalysisCodeSetObjectId = postingAnalysisCodeSetObjectId;
    }

    public String getPostingAnalysisCodeSetId() {
        return postingAnalysisCodeSetId;
    }

    public void setPostingAnalysisCodeSetId(String postingAnalysisCodeSetId) {
        this.postingAnalysisCodeSetId = postingAnalysisCodeSetId;
    }

	public double getVatRate() {
		return vatRate;
	}

	public void setVatRate(double vatRate) {
		this.vatRate = vatRate;
	}

    public String getCurrentWorkflowStateId() {
        return currentWorkflowStateId;
    }

    public void setCurrentWorkflowStateId(String currentWorkflowStateId) {
        this.currentWorkflowStateId = currentWorkflowStateId;
    }
	
}
