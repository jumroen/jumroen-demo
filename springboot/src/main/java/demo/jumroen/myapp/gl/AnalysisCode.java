package demo.jumroen.myapp.gl;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.gl.AnalysisCode")
@Entity
@Table(name = "AnalysisCode")
public class AnalysisCode {

    @Id
    @Column(name = "objectId")
    private String objectId;

    @PrePersist
    public void generateId() {
        if (this.objectId == null) {
            this.objectId = UUID.randomUUID().toString().replace("-", "");
        }
    }

    @Column(name = "sequenceNo")
    private Integer sequenceNo;

    @Column(name = "id")
    private String transactionId;

    @Column(name = "description")
    private String description;

    @Column(name = "description2")
    private String description2;

    @Column(name = "status")
    private Integer status;

    @Column(name = "chartOfAccountType")
    private Integer chartOfAccountType;

    @Column(name = "allowManualPostStatus")
    private Integer allowManualPostStatus;

    @Column(name = "allowSystemPostStatus")
    private Integer allowSystemPostStatus;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "parentAnalysisCodeObjectId")
    private AnalysisCode parentAnalysisCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisGroupObjectId")
    private AnalysisGroup analysisGroup;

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

    public Integer getChartOfAccountType() {
        return chartOfAccountType;
    }

    public void setChartOfAccountType(Integer chartOfAccountType) {
        this.chartOfAccountType = chartOfAccountType;
    }

    public Integer getAllowManualPostStatus() {
        return allowManualPostStatus;
    }

    public void setAllowManualPostStatus(Integer allowManualPostStatus) {
        this.allowManualPostStatus = allowManualPostStatus;
    }

    public Integer getAllowSystemPostStatus() {
        return allowSystemPostStatus;
    }

    public void setAllowSystemPostStatus(Integer allowSystemPostStatus) {
        this.allowSystemPostStatus = allowSystemPostStatus;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AnalysisCode getParentAnalysisCode() {
        return parentAnalysisCode;
    }

    public void setParentAnalysisCode(AnalysisCode parentAnalysisCode) {
        this.parentAnalysisCode = parentAnalysisCode;
    }

    public AnalysisGroup getAnalysisGroup() {
        return analysisGroup;
    }

    public void setAnalysisGroup(AnalysisGroup analysisGroup) {
        this.analysisGroup = analysisGroup;
    }

}
