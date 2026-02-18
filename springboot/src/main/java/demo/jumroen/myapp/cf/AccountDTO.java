package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for Account.
 */
public class AccountDTO {

    private String objectId;
    private String transactionId;
    private Date entryDate;
    private Integer enableStatus;
    private String accountName;
    private String registrationId;
    private String taxId;
    private String phone;
    private String mobile;
    private String fax;
    private String email;
    private String webSite;
    private String contactAddress;
    private String invoiceAddress;
    private String shipToAddress;
    private String address1;
    private String address2;
    private String postalCode;
    private String province;
    private String country;
    private Integer purchaseVatIncludedType;
    private Integer sellVatIncludedType;

    private Set<ContactPersonDTO> contacts = new HashSet<>();

    private String companyObjectId;
    private String companyId;
    private String accountGroupObjectId;
    private String accountGroupId;
    private String salesTeamObjectId;
    private String salesTeamId;
    private String salesPersonObjectId;
    private String salesPersonId;
    private String industryObjectId;
    private String industryId;
    private String leadSourceObjectId;
    private String leadSourceId;
    private String postingAnalysisCodeSetObjectId;
    private String postingAnalysisCodeSetId;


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

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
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

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getInvoiceAddress() {
        return invoiceAddress;
    }

    public void setInvoiceAddress(String invoiceAddress) {
        this.invoiceAddress = invoiceAddress;
    }

    public String getShipToAddress() {
        return shipToAddress;
    }

    public void setShipToAddress(String shipToAddress) {
        this.shipToAddress = shipToAddress;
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

    public Integer getPurchaseVatIncludedType() {
        return purchaseVatIncludedType;
    }

    public void setPurchaseVatIncludedType(Integer purchaseVatIncludedType) {
        this.purchaseVatIncludedType = purchaseVatIncludedType;
    }

    public Integer getSellVatIncludedType() {
        return sellVatIncludedType;
    }

    public void setSellVatIncludedType(Integer sellVatIncludedType) {
        this.sellVatIncludedType = sellVatIncludedType;
    }

    public Set<ContactPersonDTO> getContacts() {
        return contacts;
    }

    public void setContacts(Set<ContactPersonDTO> contacts) {
        this.contacts = contacts;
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

    public String getAccountGroupObjectId() {
        return accountGroupObjectId;
    }

    public void setAccountGroupObjectId(String accountGroupObjectId) {
        this.accountGroupObjectId = accountGroupObjectId;
    }

    public String getAccountGroupId() {
        return accountGroupId;
    }

    public void setAccountGroupId(String accountGroupId) {
        this.accountGroupId = accountGroupId;
    }

    public String getSalesTeamObjectId() {
        return salesTeamObjectId;
    }

    public void setSalesTeamObjectId(String salesTeamObjectId) {
        this.salesTeamObjectId = salesTeamObjectId;
    }

    public String getSalesTeamId() {
        return salesTeamId;
    }

    public void setSalesTeamId(String salesTeamId) {
        this.salesTeamId = salesTeamId;
    }

    public String getSalesPersonObjectId() {
        return salesPersonObjectId;
    }

    public void setSalesPersonObjectId(String salesPersonObjectId) {
        this.salesPersonObjectId = salesPersonObjectId;
    }

    public String getSalesPersonId() {
        return salesPersonId;
    }

    public void setSalesPersonId(String salesPersonId) {
        this.salesPersonId = salesPersonId;
    }

    public String getIndustryObjectId() {
        return industryObjectId;
    }

    public void setIndustryObjectId(String industryObjectId) {
        this.industryObjectId = industryObjectId;
    }

    public String getIndustryId() {
        return industryId;
    }

    public void setIndustryId(String industryId) {
        this.industryId = industryId;
    }

    public String getLeadSourceObjectId() {
        return leadSourceObjectId;
    }

    public void setLeadSourceObjectId(String leadSourceObjectId) {
        this.leadSourceObjectId = leadSourceObjectId;
    }

    public String getLeadSourceId() {
        return leadSourceId;
    }

    public void setLeadSourceId(String leadSourceId) {
        this.leadSourceId = leadSourceId;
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

}
