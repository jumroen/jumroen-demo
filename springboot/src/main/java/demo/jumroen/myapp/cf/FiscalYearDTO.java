package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for FiscalYear.
 */
public class FiscalYearDTO {

    private String objectId;
    private String transactionId;
    private String description;
    private Integer status;
    private Date startDate;
    private Date endDate;

    private Set<FiscalPeriodDTO> fiscalPeriods = new HashSet<>();

    private String companyObjectId;
    private String companyId;
    private String previousFiscalYearObjectId;
    private String previousFiscalYearId;
    private String nextFiscalYearObjectId;
    private String nextFiscalYearId;
    private String firstFiscalPeriodObjectId;
    private String firstFiscalPeriodId;
    private String lastFiscalPeriodObjectId;
    private String lastFiscalPeriodId;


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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Set<FiscalPeriodDTO> getFiscalPeriods() {
        return fiscalPeriods;
    }

    public void setFiscalPeriods(Set<FiscalPeriodDTO> fiscalPeriods) {
        this.fiscalPeriods = fiscalPeriods;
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

    public String getPreviousFiscalYearObjectId() {
        return previousFiscalYearObjectId;
    }

    public void setPreviousFiscalYearObjectId(String previousFiscalYearObjectId) {
        this.previousFiscalYearObjectId = previousFiscalYearObjectId;
    }

    public String getPreviousFiscalYearId() {
        return previousFiscalYearId;
    }

    public void setPreviousFiscalYearId(String previousFiscalYearId) {
        this.previousFiscalYearId = previousFiscalYearId;
    }

    public String getNextFiscalYearObjectId() {
        return nextFiscalYearObjectId;
    }

    public void setNextFiscalYearObjectId(String nextFiscalYearObjectId) {
        this.nextFiscalYearObjectId = nextFiscalYearObjectId;
    }

    public String getNextFiscalYearId() {
        return nextFiscalYearId;
    }

    public void setNextFiscalYearId(String nextFiscalYearId) {
        this.nextFiscalYearId = nextFiscalYearId;
    }

    public String getFirstFiscalPeriodObjectId() {
        return firstFiscalPeriodObjectId;
    }

    public void setFirstFiscalPeriodObjectId(String firstFiscalPeriodObjectId) {
        this.firstFiscalPeriodObjectId = firstFiscalPeriodObjectId;
    }

    public String getFirstFiscalPeriodId() {
        return firstFiscalPeriodId;
    }

    public void setFirstFiscalPeriodId(String firstFiscalPeriodId) {
        this.firstFiscalPeriodId = firstFiscalPeriodId;
    }

    public String getLastFiscalPeriodObjectId() {
        return lastFiscalPeriodObjectId;
    }

    public void setLastFiscalPeriodObjectId(String lastFiscalPeriodObjectId) {
        this.lastFiscalPeriodObjectId = lastFiscalPeriodObjectId;
    }

    public String getLastFiscalPeriodId() {
        return lastFiscalPeriodId;
    }

    public void setLastFiscalPeriodId(String lastFiscalPeriodId) {
        this.lastFiscalPeriodId = lastFiscalPeriodId;
    }

}
