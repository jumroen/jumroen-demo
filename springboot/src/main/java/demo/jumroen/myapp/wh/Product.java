package demo.jumroen.myapp.wh;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Date;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.wh.Product")
@Entity
@Table(name = "Product")
public class Product {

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

    @Column(name = "createdDate")
    private Date createdDate;

    @Column(name = "modifiedDate")
    private Date modifiedDate;

    @Column(name = "salesStartDate")
    private Date salesStartDate;

    @Column(name = "salesEndDate")
    private Date salesEndDate;

    @Column(name = "activeStatus")
    private Integer activeStatus;

    @Column(name = "stockControlStatus")
    private Integer stockControlStatus;

    @Column(name = "calculateVATStatus")
    private Integer calculateVATStatus;

    @Column(name = "smallPartStatus")
    private Integer smallPartStatus;

    @Column(name = "serialControlStatus")
    private Integer serialControlStatus;

    @Column(name = "productType")
    private Integer productType;

    @Column(name = "vatIncludedType")
    private Integer vatIncludedType;

    @Column(name = "salesVatIncludedType")
    private Integer salesVatIncludedType;

    @Column(name = "purchaseVatIncludedType")
    private Integer purchaseVatIncludedType;

    @Column(name = "barcodeId")
    private String barcodeId;

    @Column(name = "partNo")
    private String partNo;

    @Column(name = "serialNo")
    private String serialNo;

    @Column(name = "model")
    private String model;

    @Column(name = "manufacturerPartNo")
    private String manufacturerPartNo;

    @Column(name = "vendorPartNo")
    private String vendorPartNo;

    @Column(name = "salesUnitPrice")
    private Double salesUnitPrice;

    @Column(name = "lastSalesUnitPrice")
    private Double lastSalesUnitPrice;

    @Column(name = "salesUnitPriceLevel1")
    private Double salesUnitPriceLevel1;

    @Column(name = "lastSalesUnitPriceLevel1")
    private Double lastSalesUnitPriceLevel1;

    @Column(name = "salesUnitPriceLevel2")
    private Double salesUnitPriceLevel2;

    @Column(name = "lastSalesUnitPriceLevel2")
    private Double lastSalesUnitPriceLevel2;

    @Column(name = "salesUnitPriceLevel3")
    private Double salesUnitPriceLevel3;

    @Column(name = "lastSalesUnitPriceLevel3")
    private Double lastSalesUnitPriceLevel3;

    @Column(name = "purchaseUnitPrice")
    private Double purchaseUnitPrice;

    @Column(name = "lastPurchaseUnitPrice")
    private Double lastPurchaseUnitPrice;

    @Column(name = "averageUnitPrice")
    private Double averageUnitPrice;

    @Column(name = "salesUnitPriceWithVat")
    private Double salesUnitPriceWithVat;

    @Column(name = "lastSalesUnitPriceWithVat")
    private Double lastSalesUnitPriceWithVat;

    @Column(name = "salesUnitPriceWithVatLevel1")
    private Double salesUnitPriceWithVatLevel1;

    @Column(name = "lastSalesUnitPriceWithVatLevel1")
    private Double lastSalesUnitPriceWithVatLevel1;

    @Column(name = "salesUnitPriceWithVatLevel2")
    private Double salesUnitPriceWithVatLevel2;

    @Column(name = "lastSalesUnitPriceWithVatLevel2")
    private Double lastSalesUnitPriceWithVatLevel2;

    @Column(name = "salesUnitPriceWithVatLevel3")
    private Double salesUnitPriceWithVatLevel3;

    @Column(name = "lastSalesUnitPriceWithVatLevel3")
    private Double lastSalesUnitPriceWithVatLevel3;

    @Column(name = "purchaseUnitPriceWithVat")
    private Double purchaseUnitPriceWithVat;

    @Column(name = "lastPurchaseUnitPriceWithVat")
    private Double lastPurchaseUnitPriceWithVat;

    @Column(name = "averageUnitPriceWithVat")
    private Double averageUnitPriceWithVat;

    @Column(name = "onHandQuantity")
    private Double onHandQuantity;

    @Column(name = "allocatedQuantity")
    private Double allocatedQuantity;

    @Column(name = "availableQuantity")
    private Double availableQuantity;

    @Column(name = "onOrderQuantity")
    private Double onOrderQuantity;

    @Column(name = "productImageFileName1")
    private String productImageFileName1;

    @Column(name = "productImageFileName2")
    private String productImageFileName2;

    @Column(name = "productImageFileName3")
    private String productImageFileName3;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "productGroupObjectId")
    private ProductGroup productGroup;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "vendorObjectId")
    private Account vendor;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "brandObjectId")
    private MasterItem brand;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacturerNameObjectId")
    private MasterItem manufacturerName;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesUnitObjectId")
    private MasterItem salesUnit;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "purchaseUnitObjectId")
    private MasterItem purchaseUnit;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "stockUnitObjectId")
    private MasterItem stockUnit;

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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Date getSalesStartDate() {
        return salesStartDate;
    }

    public void setSalesStartDate(Date salesStartDate) {
        this.salesStartDate = salesStartDate;
    }

    public Date getSalesEndDate() {
        return salesEndDate;
    }

    public void setSalesEndDate(Date salesEndDate) {
        this.salesEndDate = salesEndDate;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public Integer getStockControlStatus() {
        return stockControlStatus;
    }

    public void setStockControlStatus(Integer stockControlStatus) {
        this.stockControlStatus = stockControlStatus;
    }

    public Integer getCalculateVATStatus() {
        return calculateVATStatus;
    }

    public void setCalculateVATStatus(Integer calculateVATStatus) {
        this.calculateVATStatus = calculateVATStatus;
    }

    public Integer getSmallPartStatus() {
        return smallPartStatus;
    }

    public void setSmallPartStatus(Integer smallPartStatus) {
        this.smallPartStatus = smallPartStatus;
    }

    public Integer getSerialControlStatus() {
        return serialControlStatus;
    }

    public void setSerialControlStatus(Integer serialControlStatus) {
        this.serialControlStatus = serialControlStatus;
    }

    public Integer getProductType() {
        return productType;
    }

    public void setProductType(Integer productType) {
        this.productType = productType;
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

    public String getBarcodeId() {
        return barcodeId;
    }

    public void setBarcodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public String getPartNo() {
        return partNo;
    }

    public void setPartNo(String partNo) {
        this.partNo = partNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturerPartNo() {
        return manufacturerPartNo;
    }

    public void setManufacturerPartNo(String manufacturerPartNo) {
        this.manufacturerPartNo = manufacturerPartNo;
    }

    public String getVendorPartNo() {
        return vendorPartNo;
    }

    public void setVendorPartNo(String vendorPartNo) {
        this.vendorPartNo = vendorPartNo;
    }

    public Double getSalesUnitPrice() {
        return salesUnitPrice;
    }

    public void setSalesUnitPrice(Double salesUnitPrice) {
        this.salesUnitPrice = salesUnitPrice;
    }

    public Double getLastSalesUnitPrice() {
        return lastSalesUnitPrice;
    }

    public void setLastSalesUnitPrice(Double lastSalesUnitPrice) {
        this.lastSalesUnitPrice = lastSalesUnitPrice;
    }

    public Double getSalesUnitPriceLevel1() {
        return salesUnitPriceLevel1;
    }

    public void setSalesUnitPriceLevel1(Double salesUnitPriceLevel1) {
        this.salesUnitPriceLevel1 = salesUnitPriceLevel1;
    }

    public Double getLastSalesUnitPriceLevel1() {
        return lastSalesUnitPriceLevel1;
    }

    public void setLastSalesUnitPriceLevel1(Double lastSalesUnitPriceLevel1) {
        this.lastSalesUnitPriceLevel1 = lastSalesUnitPriceLevel1;
    }

    public Double getSalesUnitPriceLevel2() {
        return salesUnitPriceLevel2;
    }

    public void setSalesUnitPriceLevel2(Double salesUnitPriceLevel2) {
        this.salesUnitPriceLevel2 = salesUnitPriceLevel2;
    }

    public Double getLastSalesUnitPriceLevel2() {
        return lastSalesUnitPriceLevel2;
    }

    public void setLastSalesUnitPriceLevel2(Double lastSalesUnitPriceLevel2) {
        this.lastSalesUnitPriceLevel2 = lastSalesUnitPriceLevel2;
    }

    public Double getSalesUnitPriceLevel3() {
        return salesUnitPriceLevel3;
    }

    public void setSalesUnitPriceLevel3(Double salesUnitPriceLevel3) {
        this.salesUnitPriceLevel3 = salesUnitPriceLevel3;
    }

    public Double getLastSalesUnitPriceLevel3() {
        return lastSalesUnitPriceLevel3;
    }

    public void setLastSalesUnitPriceLevel3(Double lastSalesUnitPriceLevel3) {
        this.lastSalesUnitPriceLevel3 = lastSalesUnitPriceLevel3;
    }

    public Double getPurchaseUnitPrice() {
        return purchaseUnitPrice;
    }

    public void setPurchaseUnitPrice(Double purchaseUnitPrice) {
        this.purchaseUnitPrice = purchaseUnitPrice;
    }

    public Double getLastPurchaseUnitPrice() {
        return lastPurchaseUnitPrice;
    }

    public void setLastPurchaseUnitPrice(Double lastPurchaseUnitPrice) {
        this.lastPurchaseUnitPrice = lastPurchaseUnitPrice;
    }

    public Double getAverageUnitPrice() {
        return averageUnitPrice;
    }

    public void setAverageUnitPrice(Double averageUnitPrice) {
        this.averageUnitPrice = averageUnitPrice;
    }

    public Double getSalesUnitPriceWithVat() {
        return salesUnitPriceWithVat;
    }

    public void setSalesUnitPriceWithVat(Double salesUnitPriceWithVat) {
        this.salesUnitPriceWithVat = salesUnitPriceWithVat;
    }

    public Double getLastSalesUnitPriceWithVat() {
        return lastSalesUnitPriceWithVat;
    }

    public void setLastSalesUnitPriceWithVat(Double lastSalesUnitPriceWithVat) {
        this.lastSalesUnitPriceWithVat = lastSalesUnitPriceWithVat;
    }

    public Double getSalesUnitPriceWithVatLevel1() {
        return salesUnitPriceWithVatLevel1;
    }

    public void setSalesUnitPriceWithVatLevel1(Double salesUnitPriceWithVatLevel1) {
        this.salesUnitPriceWithVatLevel1 = salesUnitPriceWithVatLevel1;
    }

    public Double getLastSalesUnitPriceWithVatLevel1() {
        return lastSalesUnitPriceWithVatLevel1;
    }

    public void setLastSalesUnitPriceWithVatLevel1(Double lastSalesUnitPriceWithVatLevel1) {
        this.lastSalesUnitPriceWithVatLevel1 = lastSalesUnitPriceWithVatLevel1;
    }

    public Double getSalesUnitPriceWithVatLevel2() {
        return salesUnitPriceWithVatLevel2;
    }

    public void setSalesUnitPriceWithVatLevel2(Double salesUnitPriceWithVatLevel2) {
        this.salesUnitPriceWithVatLevel2 = salesUnitPriceWithVatLevel2;
    }

    public Double getLastSalesUnitPriceWithVatLevel2() {
        return lastSalesUnitPriceWithVatLevel2;
    }

    public void setLastSalesUnitPriceWithVatLevel2(Double lastSalesUnitPriceWithVatLevel2) {
        this.lastSalesUnitPriceWithVatLevel2 = lastSalesUnitPriceWithVatLevel2;
    }

    public Double getSalesUnitPriceWithVatLevel3() {
        return salesUnitPriceWithVatLevel3;
    }

    public void setSalesUnitPriceWithVatLevel3(Double salesUnitPriceWithVatLevel3) {
        this.salesUnitPriceWithVatLevel3 = salesUnitPriceWithVatLevel3;
    }

    public Double getLastSalesUnitPriceWithVatLevel3() {
        return lastSalesUnitPriceWithVatLevel3;
    }

    public void setLastSalesUnitPriceWithVatLevel3(Double lastSalesUnitPriceWithVatLevel3) {
        this.lastSalesUnitPriceWithVatLevel3 = lastSalesUnitPriceWithVatLevel3;
    }

    public Double getPurchaseUnitPriceWithVat() {
        return purchaseUnitPriceWithVat;
    }

    public void setPurchaseUnitPriceWithVat(Double purchaseUnitPriceWithVat) {
        this.purchaseUnitPriceWithVat = purchaseUnitPriceWithVat;
    }

    public Double getLastPurchaseUnitPriceWithVat() {
        return lastPurchaseUnitPriceWithVat;
    }

    public void setLastPurchaseUnitPriceWithVat(Double lastPurchaseUnitPriceWithVat) {
        this.lastPurchaseUnitPriceWithVat = lastPurchaseUnitPriceWithVat;
    }

    public Double getAverageUnitPriceWithVat() {
        return averageUnitPriceWithVat;
    }

    public void setAverageUnitPriceWithVat(Double averageUnitPriceWithVat) {
        this.averageUnitPriceWithVat = averageUnitPriceWithVat;
    }

    public Double getOnHandQuantity() {
        return onHandQuantity;
    }

    public void setOnHandQuantity(Double onHandQuantity) {
        this.onHandQuantity = onHandQuantity;
    }

    public Double getAllocatedQuantity() {
        return allocatedQuantity;
    }

    public void setAllocatedQuantity(Double allocatedQuantity) {
        this.allocatedQuantity = allocatedQuantity;
    }

    public Double getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Double availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public Double getOnOrderQuantity() {
        return onOrderQuantity;
    }

    public void setOnOrderQuantity(Double onOrderQuantity) {
        this.onOrderQuantity = onOrderQuantity;
    }

    public String getProductImageFileName1() {
        return productImageFileName1;
    }

    public void setProductImageFileName1(String productImageFileName1) {
        this.productImageFileName1 = productImageFileName1;
    }

    public String getProductImageFileName2() {
        return productImageFileName2;
    }

    public void setProductImageFileName2(String productImageFileName2) {
        this.productImageFileName2 = productImageFileName2;
    }

    public String getProductImageFileName3() {
        return productImageFileName3;
    }

    public void setProductImageFileName3(String productImageFileName3) {
        this.productImageFileName3 = productImageFileName3;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public ProductGroup getProductGroup() {
        return productGroup;
    }

    public void setProductGroup(ProductGroup productGroup) {
        this.productGroup = productGroup;
    }

    public Account getVendor() {
        return vendor;
    }

    public void setVendor(Account vendor) {
        this.vendor = vendor;
    }

    public MasterItem getBrand() {
        return brand;
    }

    public void setBrand(MasterItem brand) {
        this.brand = brand;
    }

    public MasterItem getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(MasterItem manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public MasterItem getSalesUnit() {
        return salesUnit;
    }

    public void setSalesUnit(MasterItem salesUnit) {
        this.salesUnit = salesUnit;
    }

    public MasterItem getPurchaseUnit() {
        return purchaseUnit;
    }

    public void setPurchaseUnit(MasterItem purchaseUnit) {
        this.purchaseUnit = purchaseUnit;
    }

    public MasterItem getStockUnit() {
        return stockUnit;
    }

    public void setStockUnit(MasterItem stockUnit) {
        this.stockUnit = stockUnit;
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
