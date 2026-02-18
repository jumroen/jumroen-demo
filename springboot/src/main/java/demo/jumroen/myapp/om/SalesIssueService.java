package demo.jumroen.myapp.om;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

//import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.cf.SalesPerson;
import demo.jumroen.myapp.cf.SalesTeam;
import demo.jumroen.myapp.common.DynamicQueryHelper;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.wf.WorkflowDefinition;
import demo.jumroen.myapp.wf.WorkflowState;
import demo.jumroen.myapp.wf.WorkflowTransaction;
import demo.jumroen.myapp.wf.WorkflowTransactionService;
import demo.jumroen.myapp.wh.Warehouse;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

/**
 * Service for SalesIssue with support for React filter queries
 * 
 * Supported React Filters (from SalesIssueList.js):
 * - transactionId (like)
 * - entryDate:gte, entryDate:lte (date range)
 * - externalId (like)
 * - accountName (like)
 * - accountContactName (like)
 * - fromWarehouse.transactionId:eq (exact match)
 * - assignedToSalesTeam.transactionId:eq (exact match)
 * - assignedToSalesPerson.transactionId:eq (exact match)
 * - workflowTransaction.currentWorkflowState.transactionId:eq (exact match)
 */
@Service
public class SalesIssueService {

    private final SalesIssueRepository repository;
    private final PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;
    private final WorkflowTransactionService workflowTransactionService;

    @PersistenceContext
    private EntityManager em;

    public SalesIssueService(
            SalesIssueRepository repository, 
            PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository,
            WorkflowTransactionService workflowTransactionService) {
        this.repository = repository;
        this.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
        this.workflowTransactionService = workflowTransactionService;
    }

    // ========================================
    // FIND METHODS
    // ========================================

    public Optional<SalesIssue> findByObjectId(String objectId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByObjectId(companyObjectId, objectId);
    }

    public Optional<SalesIssue> findByTransactionId(String transactionId) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        return repository.findByTransactionId(companyObjectId, transactionId);
    }

    // ========================================
    // CREATE NEW
    // ========================================

    /**
     * Create a new SalesIssue with default values
     */
    public SalesIssue createNew() {
        SalesIssue entity = new SalesIssue();
        
        entity.setTransactionId("new"); 
        
        // Set default dates
        Date now = new Date();
        entity.setEntryDate(now);
        entity.setModifiedDate(now);
        entity.setTransactionDate(now);
        
        // Set company
        Company company = MyHelper.getActiveCompany();
        entity.setCompany(company);
        
        // ✅ Set defaults using MyHelper
        entity.setTransactionSource(MyHelper.getTransactionSourceById("OM"));
        entity.setTransactionType(MyHelper.getTransactionTypeById("OM_SALES_ISSUE"));
        entity.setPaymentMethod(MyHelper.getMasterItemById("CF_PAYMENT_METHOD", "CASH"));
        entity.setPaymentTerm(MyHelper.getMasterItemById("CF_PAYMENT_TERM", "1_100_BeforeShip"));
        
        // ✅ Set WorkflowTransaction
        String defaultWorkflowDefinitionId = "OM_SALES_ISSUE";
        String defaultWorkflowStateId = "NEW";

        WorkflowDefinition workflowDefinition = MyHelper.getWorkflowDefinitionById(defaultWorkflowDefinitionId);
        WorkflowState workflowState = MyHelper.getWorkflowStateById(workflowDefinition, defaultWorkflowStateId);
                
        System.out.println("SalesIssueService.createNew" +
                " workflowDefinition: " + ((workflowDefinition != null) ? workflowDefinition.getTransactionId() : "null") +
                "  workflowState: " + ((workflowState != null) ? workflowState.getTransactionId() : "null"));
        
        WorkflowTransaction workflowTransaction = new WorkflowTransaction();
        workflowTransaction.setCompany(company);
        workflowTransaction.setWorkflowDefinition(workflowDefinition);
        workflowTransaction.setCurrentWorkflowState(workflowState);
        entity.setWorkflowTransaction(workflowTransaction);
        
        String userName = MyHelper.getUserName();
        System.out.println("SalesIssueService.createNew pass0 userName: " + userName);

        User user = MyHelper.getUserById(userName);        
        AnalysisCode activeBranch =  user.getActiveBranch();
        Warehouse defaultWarehouse = MyHelper.getDefaultWarehouseByUser(user);
        Vat defaultVat = MyHelper.getDefaultVat();
        int defaultVatIncludedType =  MyHelper.getDefaultVatIncludedType();
        
        System.out.println("SalesIssueService.createNew pass1 user: " + user.getTransactionId()  + " activeBranch: " + ((activeBranch != null) ? activeBranch.getTransactionId() : "null"));
        
        SalesPerson salesPerson = MyHelper.getSalesPersonByUserId(userName);
        System.out.println("SalesIssueService.createNew pass2 salesPerson: " + ((salesPerson != null) ? salesPerson.getTransactionId() : "null"));
        SalesTeam salesTeam = (salesPerson != null) ? salesPerson.getSalesTeam() : null;
        System.out.println("SalesIssueService.createNew pass3 salesTeam: " + ((salesTeam != null) ? salesTeam.getTransactionId() : "null"));
        entity.setAssignedToSalesPerson(salesPerson);
        entity.setAssignedToSalesTeam(salesTeam);        
        entity.setEnteredUser(user);
        entity.setBranch(activeBranch);
        entity.setFromWarehouse(defaultWarehouse);
        entity.setVat(defaultVat);
        entity.setVatIncludedType(defaultVatIncludedType);
        
        // Set default amounts
        entity.setAmount(0.0);
        entity.setTotalProductAmountNoVat(0.0);
        entity.setTotalProductAmountWithVat(0.0);
        entity.setMasterDiscountAmount(0.0);
        entity.setTotalDiscountAmount(0.0);
        entity.setTotalTransportationAmount(0.0);
        entity.setTotalTransportationAmount2(0.0);
        entity.setTotalVatAmount(0.0);
        entity.setSubTotalAmount(0.0);
        entity.setNetTotalAmount(0.0);
        entity.setTotalAmount(0.0);        
        
        // Set default flags
        entity.setNoVatTransactionStatus(0);
        entity.setManualCalculateStatus(0);
        
        return entity;
    }

    /**
     * Generate transaction ID with format: SI-YYYYMM-XXXX
     */
    private String generateTransactionId() {
        String companyObjectId = MyHelper.getActiveCompanyId();
        String prefix = "SI-" + new SimpleDateFormat("yyyyMM").format(new Date()) + "-";
        long count = repository.countByTransactionIdPrefix(companyObjectId, prefix);
        return prefix + String.format("%04d", count + 1);
    }

    // ========================================
    // SAVE & DELETE
    // ========================================

    @Transactional
    public SalesIssue save(SalesIssue entity) {
        
        boolean isNew = (entity.getObjectId() == null || entity.getObjectId().isEmpty());
        Date now = new Date();
        
        System.out.println("SalesIssueService.save isNew: " + isNew);
        
        if (isNew) {
            entity.setCompany(MyHelper.getActiveCompany());            
            String transactionId = MyHelper.generateTransactionId("SALESISSUE");
            entity.setTransactionId(transactionId);            
            entity.setEntryDate(now);
        } 
        entity.setModifiedDate(now);
        
        // ✅ Set company for all details
        for (SalesIssueDetail detail : entity.getSalesIssueDetails()) {
            detail.setCompany(MyHelper.getActiveCompany());
            detail.setSalesIssue(entity);
        }
        
        // ✅ Save PostingAnalysisCodeSet if present
        if (entity.getPostingAnalysisCodeSet() != null) {
            PostingAnalysisCodeSet pacs = entity.getPostingAnalysisCodeSet();
            pacs.setCompany(MyHelper.getActiveCompany());
            
            // Generate transactionId if new
            if (pacs.getObjectId() == null || pacs.getObjectId().isEmpty()) {
                String pacsId = MyHelper.generateTransactionId("PACS");
                pacs.setTransactionId(pacsId);
            }
            
            // Save PostingAnalysisCodeSet first
            pacs = postingAnalysisCodeSetRepository.save(pacs);
            entity.setPostingAnalysisCodeSet(pacs);
        }
        
        if (isNew) {
            // ========================================
            // CREATE NEW - Follow ZK pattern:
            // 1. Save SalesIssue first (without workflowTransaction)
            // 2. Create and save WorkflowTransaction with sourceObjectId
            // 3. Update SalesIssue with saved WorkflowTransaction
            // ========================================
            
            // Temporarily detach workflowTransaction (if any)
            entity.setWorkflowTransaction(null);
            
            // Save SalesIssue first to get objectId
            entity = repository.save(entity);
            em.flush();
            
            System.out.println("SalesIssueService.save - SalesIssue saved with objectId: " + entity.getObjectId());
            
            // ✅ Always create new WorkflowTransaction for new SalesIssue
            String defaultWorkflowDefinitionId = "OM_SALES_ISSUE";
            String defaultWorkflowStateId = "NEW";
            
            WorkflowDefinition workflowDefinition = MyHelper.getWorkflowDefinitionById(defaultWorkflowDefinitionId);
            WorkflowState workflowState = MyHelper.getWorkflowStateById(workflowDefinition, defaultWorkflowStateId);
            
            System.out.println("SalesIssueService.save - Creating WorkflowTransaction" +
                    " workflowDefinition: " + ((workflowDefinition != null) ? workflowDefinition.getTransactionId() : "null") +
                    " workflowState: " + ((workflowState != null) ? workflowState.getTransactionId() : "null"));
            
            WorkflowTransaction workflowTransaction = new WorkflowTransaction();
            workflowTransaction.setCompany(MyHelper.getActiveCompany());
            workflowTransaction.setWorkflowDefinition(workflowDefinition);
            workflowTransaction.setCurrentWorkflowState(workflowState);
            workflowTransaction.setSourceObjectId(entity.getObjectId());
                        
            workflowTransaction = workflowTransactionService.save(workflowTransaction);
            System.out.println("SalesIssueService.save - WorkflowTransaction saved with objectId: " + workflowTransaction.getObjectId());
            
            // Update SalesIssue with saved WorkflowTransaction
            entity.setWorkflowTransaction(workflowTransaction);
            entity = repository.save(entity);
            
        } else {
            // ========================================
            // UPDATE EXISTING
            // ========================================
            
            // Update WorkflowTransaction if present
            WorkflowTransaction workflowTransaction = entity.getWorkflowTransaction();
            if (workflowTransaction != null && workflowTransaction.getObjectId() != null) {
            	
            	if (workflowTransaction.getWorkflowDefinition() == null ||
            		workflowTransaction.getCurrentWorkflowState() == null) {
            		
	                String defaultWorkflowDefinitionId = "OM_SALES_ISSUE";
	                String defaultWorkflowStateId = "NEW";
	                
	                WorkflowDefinition workflowDefinition = MyHelper.getWorkflowDefinitionById(defaultWorkflowDefinitionId);
	                WorkflowState workflowState = MyHelper.getWorkflowStateById(workflowDefinition, defaultWorkflowStateId);
	                
	                System.out.println("SalesIssueService.save - Creating WorkflowTransaction" +
	                        " workflowDefinition: " + ((workflowDefinition != null) ? workflowDefinition.getTransactionId() : "null") +
	                        " workflowState: " + ((workflowState != null) ? workflowState.getTransactionId() : "null"));
	                
	                workflowTransaction.setWorkflowDefinition(workflowDefinition);
	                workflowTransaction.setCurrentWorkflowState(workflowState);
            	}            	
                workflowTransaction = workflowTransactionService.save(workflowTransaction);
                entity.setWorkflowTransaction(workflowTransaction);
            }
            
            entity = repository.save(entity);
        }
        
        return entity;
    }

    @Transactional
    public void delete(String objectId) {
        repository.deleteById(objectId);
    }

    // ========================================
    // ENQUIRY WITH DYNAMIC FILTERS
    // ========================================

    /**
     * Enquiry with dynamic filters from React frontend
     * 
     * Supported filter formats:
     * - fieldName (like search, e.g., "transactionId" → "transactionId LIKE %value%")
     * - fieldName:eq (exact match, e.g., "status:eq" → "status = value")
     * - fieldName:gte (greater than or equal, e.g., "entryDate:gte" → "entryDate >= value")
     * - fieldName:lte (less than or equal, e.g., "entryDate:lte" → "entryDate <= value")
     * - nested.field:eq (nested entity, e.g., "fromWarehouse.transactionId:eq")
     * 
     * @param filters Map of filter key-value pairs from React
     * @param pageable Pagination settings
     * @return Page of SalesIssue matching filters
     */
    @Transactional
    public Page<SalesIssue> enquiry(Map<String, String> filters, Pageable pageable) {
        String companyObjectId = MyHelper.getActiveCompanyId();
        
        // Log filters for debugging
        System.out.println("SalesIssueService.enquiry filters: " + filters);
        
        // Use DynamicQueryHelper for flexible filtering
        return DynamicQueryHelper.enquiry(em, SalesIssue.class, filters, pageable, companyObjectId);
    }
    
}
