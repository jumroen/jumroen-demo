package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for WithholdingTax.
 */
public class WithholdingTaxDTO {

    private String objectId;
    private String transactionId;
    private String type;
    private String description;
    private Double rate;


    private String companyObjectId;
    private String companyId;
    private String accountCodeReceivableObjectId;
    private String accountCodeReceivableId;
    private String accountCodePayableObjectId;
    private String accountCodePayableId;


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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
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

    public String getAccountCodeReceivableObjectId() {
        return accountCodeReceivableObjectId;
    }

    public void setAccountCodeReceivableObjectId(String accountCodeReceivableObjectId) {
        this.accountCodeReceivableObjectId = accountCodeReceivableObjectId;
    }

    public String getAccountCodeReceivableId() {
        return accountCodeReceivableId;
    }

    public void setAccountCodeReceivableId(String accountCodeReceivableId) {
        this.accountCodeReceivableId = accountCodeReceivableId;
    }

    public String getAccountCodePayableObjectId() {
        return accountCodePayableObjectId;
    }

    public void setAccountCodePayableObjectId(String accountCodePayableObjectId) {
        this.accountCodePayableObjectId = accountCodePayableObjectId;
    }

    public String getAccountCodePayableId() {
        return accountCodePayableId;
    }

    public void setAccountCodePayableId(String accountCodePayableId) {
        this.accountCodePayableId = accountCodePayableId;
    }

}
