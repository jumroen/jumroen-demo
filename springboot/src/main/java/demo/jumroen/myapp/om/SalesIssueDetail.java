package demo.jumroen.myapp.om;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.wh.Product;
import demo.jumroen.myapp.wh.ProductSerial;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.om.SalesIssueDetail")
@Entity
@Table(name = "SalesIssueDetail")
public class SalesIssueDetail {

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

    @Column(name = "productVendorPartNo")
    private String productVendorPartNo;

    @Column(name = "status")
    private Integer status;

    @Column(name = "quantity")
    private Double quantity;

    @Column(name = "unitAmountWithVat")
    private Double unitAmountWithVat;

    @Column(name = "unitAmount")
    private Double unitAmount;

    @Column(name = "subTotalAmount")
    private Double subTotalAmount;

    @Column(name = "subTotalAmountNoVat")
    private Double subTotalAmountNoVat;

    @Column(name = "subTotalAmountWithVat")
    private Double subTotalAmountWithVat;

    @Column(name = "masterDiscountAmount")
    private Double masterDiscountAmount;

    @Column(name = "discountAmount")
    private Double discountAmount;

    @Column(name = "discountAmountWithVat")
    private Double discountAmountWithVat;

    @Column(name = "transportationAmount")
    private Double transportationAmount;

    @Column(name = "transportationAmount2")
    private Double transportationAmount2;

    @Column(name = "transportationAmountWithVat")
    private Double transportationAmountWithVat;

    @Column(name = "transportationAmountWithVat2")
    private Double transportationAmountWithVat2;

    @Column(name = "totalDiscountAmount")
    private Double totalDiscountAmount;

    @Column(name = "netTotalAmount")
    private Double netTotalAmount;

    @Column(name = "vatAmount")
    private Double vatAmount;

    @Column(name = "totalAmount")
    private Double totalAmount;

    @Column(name = "costOfSalesAmount")
    private Double costOfSalesAmount;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "branchObjectId")
    private AnalysisCode branch;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "salesIssueObjectId")
    private SalesIssue salesIssue;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "productObjectId")
    private Product product;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "productSerialObjectId")
    private ProductSerial productSerial;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "vatObjectId")
    private Vat vat;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "unitObjectId")
    private MasterItem unit;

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

    public String getProductVendorPartNo() {
        return productVendorPartNo;
    }

    public void setProductVendorPartNo(String productVendorPartNo) {
        this.productVendorPartNo = productVendorPartNo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getUnitAmountWithVat() {
        return unitAmountWithVat;
    }

    public void setUnitAmountWithVat(Double unitAmountWithVat) {
        this.unitAmountWithVat = unitAmountWithVat;
    }

    public Double getUnitAmount() {
        return unitAmount;
    }

    public void setUnitAmount(Double unitAmount) {
        this.unitAmount = unitAmount;
    }

    public Double getSubTotalAmount() {
        return subTotalAmount;
    }

    public void setSubTotalAmount(Double subTotalAmount) {
        this.subTotalAmount = subTotalAmount;
    }

    public Double getSubTotalAmountNoVat() {
        return subTotalAmountNoVat;
    }

    public void setSubTotalAmountNoVat(Double subTotalAmountNoVat) {
        this.subTotalAmountNoVat = subTotalAmountNoVat;
    }

    public Double getSubTotalAmountWithVat() {
        return subTotalAmountWithVat;
    }

    public void setSubTotalAmountWithVat(Double subTotalAmountWithVat) {
        this.subTotalAmountWithVat = subTotalAmountWithVat;
    }

    public Double getMasterDiscountAmount() {
        return masterDiscountAmount;
    }

    public void setMasterDiscountAmount(Double masterDiscountAmount) {
        this.masterDiscountAmount = masterDiscountAmount;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public Double getDiscountAmountWithVat() {
        return discountAmountWithVat;
    }

    public void setDiscountAmountWithVat(Double discountAmountWithVat) {
        this.discountAmountWithVat = discountAmountWithVat;
    }

    public Double getTransportationAmount() {
        return transportationAmount;
    }

    public void setTransportationAmount(Double transportationAmount) {
        this.transportationAmount = transportationAmount;
    }

    public Double getTransportationAmount2() {
        return transportationAmount2;
    }

    public void setTransportationAmount2(Double transportationAmount2) {
        this.transportationAmount2 = transportationAmount2;
    }

    public Double getTransportationAmountWithVat() {
        return transportationAmountWithVat;
    }

    public void setTransportationAmountWithVat(Double transportationAmountWithVat) {
        this.transportationAmountWithVat = transportationAmountWithVat;
    }

    public Double getTransportationAmountWithVat2() {
        return transportationAmountWithVat2;
    }

    public void setTransportationAmountWithVat2(Double transportationAmountWithVat2) {
        this.transportationAmountWithVat2 = transportationAmountWithVat2;
    }

    public Double getTotalDiscountAmount() {
        return totalDiscountAmount;
    }

    public void setTotalDiscountAmount(Double totalDiscountAmount) {
        this.totalDiscountAmount = totalDiscountAmount;
    }

    public Double getNetTotalAmount() {
        return netTotalAmount;
    }

    public void setNetTotalAmount(Double netTotalAmount) {
        this.netTotalAmount = netTotalAmount;
    }

    public Double getVatAmount() {
        return vatAmount;
    }

    public void setVatAmount(Double vatAmount) {
        this.vatAmount = vatAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getCostOfSalesAmount() {
        return costOfSalesAmount;
    }

    public void setCostOfSalesAmount(Double costOfSalesAmount) {
        this.costOfSalesAmount = costOfSalesAmount;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public AnalysisCode getBranch() {
        return branch;
    }

    public void setBranch(AnalysisCode branch) {
        this.branch = branch;
    }

    public SalesIssue getSalesIssue() {
        return salesIssue;
    }

    public void setSalesIssue(SalesIssue salesIssue) {
        this.salesIssue = salesIssue;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public ProductSerial getProductSerial() {
        return productSerial;
    }

    public void setProductSerial(ProductSerial productSerial) {
        this.productSerial = productSerial;
    }

    public Vat getVat() {
        return vat;
    }

    public void setVat(Vat vat) {
        this.vat = vat;
    }

    public MasterItem getUnit() {
        return unit;
    }

    public void setUnit(MasterItem unit) {
        this.unit = unit;
    }

}
