package demo.jumroen.myapp.gl;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import demo.jumroen.myapp.cf.Company;

import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;

@Cache(usage = CacheConcurrencyStrategy.READ_WRITE, region = "com.dimension.myapp.gl.PostingAnalysisCodeSet")
@Entity
@Table(name = "PostingAnalysisCodeSet")
public class PostingAnalysisCodeSet {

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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyObjectId", nullable = false)
	private Company company;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "PostingAnalysisCodeSetItems", joinColumns = @JoinColumn(name = "postingAnalysisCodeSetObjectId"), inverseJoinColumns = @JoinColumn(name = "analysisCodeObjectId"))
	@OrderBy("objectId ASC")
	private Set<AnalysisCode> analysisCodes = new LinkedHashSet<>();

	// ========================================
	// Getters and Setters
	// ========================================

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

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	public Set<AnalysisCode> getAnalysisCodes() {
		return analysisCodes;
	}

	public void setAnalysisCodes(Set<AnalysisCode> analysisCodes) {
		this.analysisCodes = analysisCodes;
	}
}