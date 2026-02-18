package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.Date;

/**
 * Auto-generated DTO for PostingAnalysisCodeSet.
 */
public class PostingAnalysisCodeSetDTO {

    private String objectId;
    private String transactionId;
    private String description;


    private String companyObjectId;
    private String companyId;

    private Set<AnalysisCodeDTO> analysisCodes = new HashSet<>();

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

    public Set<AnalysisCodeDTO> getAnalysisCodes() {
        return analysisCodes;
    }

    public void setAnalysisCodes(Set<AnalysisCodeDTO> analysisCodes) {
        this.analysisCodes = analysisCodes;
    }

}
