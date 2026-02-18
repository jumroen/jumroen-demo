package demo.jumroen.myapp.wh;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.wh.ProductGroup")
@Entity
@Table(name = "ProductGroup")
public class ProductGroup {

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

    @Column(name = "description")
    private String description;

    @Column(name = "vatIncludedType")
    private Integer vatIncludedType;

    @Column(name = "salesVatIncludedType")
    private Integer salesVatIncludedType;

    @Column(name = "purchaseVatIncludedType")
    private Integer purchaseVatIncludedType;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "parentProductGroupObjectId")
    private ProductGroup parentProductGroup;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeObjectId")
    private AnalysisCode analysisCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeCOSObjectId")
    private AnalysisCode analysisCodeCOS;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeIncome1ObjectId")
    private AnalysisCode analysisCodeIncome1;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeIncome2ObjectId")
    private AnalysisCode analysisCodeIncome2;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeExpense1ObjectId")
    private AnalysisCode analysisCodeExpense1;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeExpense2ObjectId")
    private AnalysisCode analysisCodeExpense2;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeAssetObjectId")
    private AnalysisCode analysisCodeAsset;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeWIPObjectId")
    private AnalysisCode analysisCodeWIP;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetObjectId")
    private AnalysisCodeSet analysisCodeSet;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetCOSObjectId")
    private AnalysisCodeSet analysisCodeSetCOS;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetIncome1ObjectId")
    private AnalysisCodeSet analysisCodeSetIncome1;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetIncome2ObjectId")
    private AnalysisCodeSet analysisCodeSetIncome2;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetAssetObjectId")
    private AnalysisCodeSet analysisCodeSetAsset;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "analysisCodeSetWIPObjectId")
    private AnalysisCodeSet analysisCodeSetWIP;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeObjectId")
    private PostingAnalysisCodeSet postingAnalysisCode;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeCOSObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeCOS;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeIncome1ObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeIncome1;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeIncome2ObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeIncome2;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeAssetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeAsset;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeWIPObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeWIP;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSet;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetCOSObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSetCOS;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetIncome1ObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSetIncome1;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetIncome2ObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSetIncome2;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetAssetObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSetAsset;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "postingAnalysisCodeSetWIPObjectId")
    private PostingAnalysisCodeSet postingAnalysisCodeSetWIP;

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

    public Integer getVatIncludedType() {
        return vatIncludedType;
    }

    public void setVatIncludedType(Integer vatIncludedType) {
        this.vatIncludedType = vatIncludedType;
    }

    public Integer getSalesVatIncludedType() {
        return salesVatIncludedType;
    }

    public void setSalesVatIncludedType(Integer salesVatIncludedType) {
        this.salesVatIncludedType = salesVatIncludedType;
    }

    public Integer getPurchaseVatIncludedType() {
        return purchaseVatIncludedType;
    }

    public void setPurchaseVatIncludedType(Integer purchaseVatIncludedType) {
        this.purchaseVatIncludedType = purchaseVatIncludedType;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public ProductGroup getParentProductGroup() {
        return parentProductGroup;
    }

    public void setParentProductGroup(ProductGroup parentProductGroup) {
        this.parentProductGroup = parentProductGroup;
    }

    public AnalysisCode getAnalysisCode() {
        return analysisCode;
    }

    public void setAnalysisCode(AnalysisCode analysisCode) {
        this.analysisCode = analysisCode;
    }

    public AnalysisCode getAnalysisCodeCOS() {
        return analysisCodeCOS;
    }

    public void setAnalysisCodeCOS(AnalysisCode analysisCodeCOS) {
        this.analysisCodeCOS = analysisCodeCOS;
    }

    public AnalysisCode getAnalysisCodeIncome1() {
        return analysisCodeIncome1;
    }

    public void setAnalysisCodeIncome1(AnalysisCode analysisCodeIncome1) {
        this.analysisCodeIncome1 = analysisCodeIncome1;
    }

    public AnalysisCode getAnalysisCodeIncome2() {
        return analysisCodeIncome2;
    }

    public void setAnalysisCodeIncome2(AnalysisCode analysisCodeIncome2) {
        this.analysisCodeIncome2 = analysisCodeIncome2;
    }

    public AnalysisCode getAnalysisCodeExpense1() {
        return analysisCodeExpense1;
    }

    public void setAnalysisCodeExpense1(AnalysisCode analysisCodeExpense1) {
        this.analysisCodeExpense1 = analysisCodeExpense1;
    }

    public AnalysisCode getAnalysisCodeExpense2() {
        return analysisCodeExpense2;
    }

    public void setAnalysisCodeExpense2(AnalysisCode analysisCodeExpense2) {
        this.analysisCodeExpense2 = analysisCodeExpense2;
    }

    public AnalysisCode getAnalysisCodeAsset() {
        return analysisCodeAsset;
    }

    public void setAnalysisCodeAsset(AnalysisCode analysisCodeAsset) {
        this.analysisCodeAsset = analysisCodeAsset;
    }

    public AnalysisCode getAnalysisCodeWIP() {
        return analysisCodeWIP;
    }

    public void setAnalysisCodeWIP(AnalysisCode analysisCodeWIP) {
        this.analysisCodeWIP = analysisCodeWIP;
    }

    public AnalysisCodeSet getAnalysisCodeSet() {
        return analysisCodeSet;
    }

    public void setAnalysisCodeSet(AnalysisCodeSet analysisCodeSet) {
        this.analysisCodeSet = analysisCodeSet;
    }

    public AnalysisCodeSet getAnalysisCodeSetCOS() {
        return analysisCodeSetCOS;
    }

    public void setAnalysisCodeSetCOS(AnalysisCodeSet analysisCodeSetCOS) {
        this.analysisCodeSetCOS = analysisCodeSetCOS;
    }

    public AnalysisCodeSet getAnalysisCodeSetIncome1() {
        return analysisCodeSetIncome1;
    }

    public void setAnalysisCodeSetIncome1(AnalysisCodeSet analysisCodeSetIncome1) {
        this.analysisCodeSetIncome1 = analysisCodeSetIncome1;
    }

    public AnalysisCodeSet getAnalysisCodeSetIncome2() {
        return analysisCodeSetIncome2;
    }

    public void setAnalysisCodeSetIncome2(AnalysisCodeSet analysisCodeSetIncome2) {
        this.analysisCodeSetIncome2 = analysisCodeSetIncome2;
    }

    public AnalysisCodeSet getAnalysisCodeSetAsset() {
        return analysisCodeSetAsset;
    }

    public void setAnalysisCodeSetAsset(AnalysisCodeSet analysisCodeSetAsset) {
        this.analysisCodeSetAsset = analysisCodeSetAsset;
    }

    public AnalysisCodeSet getAnalysisCodeSetWIP() {
        return analysisCodeSetWIP;
    }

    public void setAnalysisCodeSetWIP(AnalysisCodeSet analysisCodeSetWIP) {
        this.analysisCodeSetWIP = analysisCodeSetWIP;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCode() {
        return postingAnalysisCode;
    }

    public void setPostingAnalysisCode(PostingAnalysisCodeSet postingAnalysisCode) {
        this.postingAnalysisCode = postingAnalysisCode;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeCOS() {
        return postingAnalysisCodeCOS;
    }

    public void setPostingAnalysisCodeCOS(PostingAnalysisCodeSet postingAnalysisCodeCOS) {
        this.postingAnalysisCodeCOS = postingAnalysisCodeCOS;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeIncome1() {
        return postingAnalysisCodeIncome1;
    }

    public void setPostingAnalysisCodeIncome1(PostingAnalysisCodeSet postingAnalysisCodeIncome1) {
        this.postingAnalysisCodeIncome1 = postingAnalysisCodeIncome1;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeIncome2() {
        return postingAnalysisCodeIncome2;
    }

    public void setPostingAnalysisCodeIncome2(PostingAnalysisCodeSet postingAnalysisCodeIncome2) {
        this.postingAnalysisCodeIncome2 = postingAnalysisCodeIncome2;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeAsset() {
        return postingAnalysisCodeAsset;
    }

    public void setPostingAnalysisCodeAsset(PostingAnalysisCodeSet postingAnalysisCodeAsset) {
        this.postingAnalysisCodeAsset = postingAnalysisCodeAsset;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeWIP() {
        return postingAnalysisCodeWIP;
    }

    public void setPostingAnalysisCodeWIP(PostingAnalysisCodeSet postingAnalysisCodeWIP) {
        this.postingAnalysisCodeWIP = postingAnalysisCodeWIP;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSet() {
        return postingAnalysisCodeSet;
    }

    public void setPostingAnalysisCodeSet(PostingAnalysisCodeSet postingAnalysisCodeSet) {
        this.postingAnalysisCodeSet = postingAnalysisCodeSet;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSetCOS() {
        return postingAnalysisCodeSetCOS;
    }

    public void setPostingAnalysisCodeSetCOS(PostingAnalysisCodeSet postingAnalysisCodeSetCOS) {
        this.postingAnalysisCodeSetCOS = postingAnalysisCodeSetCOS;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSetIncome1() {
        return postingAnalysisCodeSetIncome1;
    }

    public void setPostingAnalysisCodeSetIncome1(PostingAnalysisCodeSet postingAnalysisCodeSetIncome1) {
        this.postingAnalysisCodeSetIncome1 = postingAnalysisCodeSetIncome1;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSetIncome2() {
        return postingAnalysisCodeSetIncome2;
    }

    public void setPostingAnalysisCodeSetIncome2(PostingAnalysisCodeSet postingAnalysisCodeSetIncome2) {
        this.postingAnalysisCodeSetIncome2 = postingAnalysisCodeSetIncome2;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSetAsset() {
        return postingAnalysisCodeSetAsset;
    }

    public void setPostingAnalysisCodeSetAsset(PostingAnalysisCodeSet postingAnalysisCodeSetAsset) {
        this.postingAnalysisCodeSetAsset = postingAnalysisCodeSetAsset;
    }

    public PostingAnalysisCodeSet getPostingAnalysisCodeSetWIP() {
        return postingAnalysisCodeSetWIP;
    }

    public void setPostingAnalysisCodeSetWIP(PostingAnalysisCodeSet postingAnalysisCodeSetWIP) {
        this.postingAnalysisCodeSetWIP = postingAnalysisCodeSetWIP;
    }

}
