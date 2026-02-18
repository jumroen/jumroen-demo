package demo.jumroen.myapp.gl;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;

import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.gl.AnalysisGroup")
@Entity
@Table(name = "AnalysisGroup")
public class AnalysisGroup {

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

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "parentAnalysisGroupObjectId")
    private AnalysisGroup parentAnalysisGroup;

    @OneToMany(mappedBy = "analysisGroup", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<AnalysisCode> analysisCodes = new HashSet<>();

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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AnalysisGroup getParentAnalysisGroup() {
        return parentAnalysisGroup;
    }

    public void setParentAnalysisGroup(AnalysisGroup parentAnalysisGroup) {
        this.parentAnalysisGroup = parentAnalysisGroup;
    }

    public Set<AnalysisCode> getAnalysisCodes() {
        return analysisCodes;
    }

    public void setAnalysisCodes(Set<AnalysisCode> analysisCodes) {
        this.analysisCodes = analysisCodes;
    }

}
