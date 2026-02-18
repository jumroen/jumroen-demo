package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for SalesTeam.
 */
public class SalesTeamDTO {

    private String objectId;
    private String transactionId;
    private String description;
    private Integer enableStatus;
    private Integer productPriceLevel;

    private Set<SalesPersonDTO> salesPersons = new HashSet<>();

    private String companyObjectId;
    private String companyId;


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

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public Integer getProductPriceLevel() {
        return productPriceLevel;
    }

    public void setProductPriceLevel(Integer productPriceLevel) {
        this.productPriceLevel = productPriceLevel;
    }

    public Set<SalesPersonDTO> getSalesPersons() {
        return salesPersons;
    }

    public void setSalesPersons(Set<SalesPersonDTO> salesPersons) {
        this.salesPersons = salesPersons;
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

}
