package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for AnalysisGroup.
 */
public class AnalysisGroupDTO {

    private String objectId;
    private Integer sequenceNo;
    private String transactionId;
    private String description;
    private String description2;
    private Integer status;

    private Set<AnalysisCodeDTO> analysisCodes = new HashSet<>();

    private String companyObjectId;
    private String companyId;
    private String parentAnalysisGroupObjectId;
    private String parentAnalysisGroupId;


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

    public String getDescription2() {
        return description2;
    }

    public void setDescription2(String description2) {
        this.description2 = description2;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Set<AnalysisCodeDTO> getAnalysisCodes() {
        return analysisCodes;
    }

    public void setAnalysisCodes(Set<AnalysisCodeDTO> analysisCodes) {
        this.analysisCodes = analysisCodes;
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

    public String getParentAnalysisGroupObjectId() {
        return parentAnalysisGroupObjectId;
    }

    public void setParentAnalysisGroupObjectId(String parentAnalysisGroupObjectId) {
        this.parentAnalysisGroupObjectId = parentAnalysisGroupObjectId;
    }

    public String getParentAnalysisGroupId() {
        return parentAnalysisGroupId;
    }

    public void setParentAnalysisGroupId(String parentAnalysisGroupId) {
        this.parentAnalysisGroupId = parentAnalysisGroupId;
    }

}
