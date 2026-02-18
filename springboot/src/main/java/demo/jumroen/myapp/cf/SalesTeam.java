package demo.jumroen.myapp.cf;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Set;
import java.util.HashSet;

@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE, region = "com.dimension.myapp.cf.SalesTeam")
@Entity
@Table(name = "SalesTeam")
public class SalesTeam {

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

    @Column(name = "enableStatus")
    private Integer enableStatus;

    @Column(name = "productPriceLevel")
    private Integer productPriceLevel;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "companyObjectId")
    private Company company;

    @OneToMany(mappedBy = "salesTeam", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<SalesPerson> salesPersons = new HashSet<>();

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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Set<SalesPerson> getSalesPersons() {
        return salesPersons;
    }

    public void setSalesPersons(Set<SalesPerson> salesPersons) {
        this.salesPersons = salesPersons;
    }

}
