package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.BankBook")
@Entity
@Table(name = "BankBook")
public class BankBook {

    @Id
    @Column(name = "objectId")
    private String objectId;

    @PrePersist
    public void generateId() {
        if (this.objectId == null) {
            this.objectId = UUID.randomUUID().toString().replace("-", "");
        }
    }

    @Column(name = "id")
    private String transactionId;

    @Column(name = "bankBookName")
    private String bankBookName;

    @Column(name = "enableStatus")
    private Integer enableStatus;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "bankObjectId")
    private MasterItem bank;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "bankBranchObjectId")
    private MasterItem bankBranch;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "bankBookTypeObjectId")
    private MasterItem bankBookType;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeObjectId")
    private AnalysisCode analysisCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSet;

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

    public String getBankBookName() {
        return bankBookName;
    }

    public void setBankBookName(String bankBookName) {
        this.bankBookName = bankBookName;
    }

    public Integer getEnableStatus() {
        return enableStatus;
    }

    public void setEnableStatus(Integer enableStatus) {
        this.enableStatus = enableStatus;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public MasterItem getBank() {
        return bank;
    }

    public void setBank(MasterItem bank) {
        this.bank = bank;
    }

    public MasterItem getBankBranch() {
        return bankBranch;
    }

    public void setBankBranch(MasterItem bankBranch) {
        this.bankBranch = bankBranch;
    }

    public MasterItem getBankBookType() {
        return bankBookType;
    }

    public void setBankBookType(MasterItem bankBookType) {
        this.bankBookType = bankBookType;
    }

    public AnalysisCode getAnalysisCode() {
        return analysisCode;
    }

    public void setAnalysisCode(AnalysisCode analysisCode) {
        this.analysisCode = analysisCode;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSet() {
        return postingAnalysisCodeSet;
    }

    public void setPostingAnalysisCodeSet(PostingAnalysisCodeSet postingAnalysisCodeSet) {
        this.postingAnalysisCodeSet = postingAnalysisCodeSet;
    }

}
