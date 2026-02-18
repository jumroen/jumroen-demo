package demo.jumroen.myapp.om;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.AccountRepository;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.cf.ContactPerson;
import demo.jumroen.myapp.cf.ContactPersonRepository;
import demo.jumroen.myapp.cf.SalesPerson;
import demo.jumroen.myapp.cf.SalesPersonRepository;
import demo.jumroen.myapp.cf.SalesTeam;
import demo.jumroen.myapp.cf.SalesTeamRepository;
import demo.jumroen.myapp.cf.TransactionSource;
import demo.jumroen.myapp.cf.TransactionSourceRepository;
import demo.jumroen.myapp.cf.TransactionType;
import demo.jumroen.myapp.cf.TransactionTypeRepository;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gf.UserRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetMapper;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.tax.VatRepository;
import demo.jumroen.myapp.wf.WorkflowTransaction;
import demo.jumroen.myapp.wf.WorkflowTransactionRepository;
import demo.jumroen.myapp.wh.Warehouse;
import demo.jumroen.myapp.wh.WarehouseRepository;

@Component
public class SalesIssueMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static UserRepository userRepository;
    private static SalesTeamRepository salesTeamRepository;
    private static SalesPersonRepository salesPersonRepository;
    private static AccountRepository accountRepository;
    private static ContactPersonRepository contactPersonRepository;
    private static WorkflowTransactionRepository workflowTransactionRepository;
    private static WarehouseRepository warehouseRepository;
    private static TransactionSourceRepository transactionSourceRepository;
    private static TransactionTypeRepository transactionTypeRepository;
    private static VatRepository vatRepository;
    private static MasterItemRepository masterItemRepository;
    private static PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;
    private static SalesIssueDetailRepository salesIssueDetailRepository;

    public SalesIssueMapper(AnalysisCodeRepository analysisCodeRepository, UserRepository userRepository, SalesTeamRepository salesTeamRepository, SalesPersonRepository salesPersonRepository, AccountRepository accountRepository, ContactPersonRepository contactPersonRepository, WorkflowTransactionRepository workflowTransactionRepository, WarehouseRepository warehouseRepository, TransactionSourceRepository transactionSourceRepository, TransactionTypeRepository transactionTypeRepository, VatRepository vatRepository, MasterItemRepository masterItemRepository, PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository, SalesIssueDetailRepository salesIssueDetailRepository) {
        SalesIssueMapper.analysisCodeRepository = analysisCodeRepository;
        SalesIssueMapper.userRepository = userRepository;
        SalesIssueMapper.salesTeamRepository = salesTeamRepository;
        SalesIssueMapper.salesPersonRepository = salesPersonRepository;
        SalesIssueMapper.accountRepository = accountRepository;
        SalesIssueMapper.contactPersonRepository = contactPersonRepository;
        SalesIssueMapper.workflowTransactionRepository = workflowTransactionRepository;
        SalesIssueMapper.warehouseRepository = warehouseRepository;
        SalesIssueMapper.transactionSourceRepository = transactionSourceRepository;
        SalesIssueMapper.transactionTypeRepository = transactionTypeRepository;
        SalesIssueMapper.vatRepository = vatRepository;
        SalesIssueMapper.masterItemRepository = masterItemRepository;
        SalesIssueMapper.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
        SalesIssueMapper.salesIssueDetailRepository = salesIssueDetailRepository;
    }

    public static SalesIssueDTO toDTO(SalesIssue entity) {
        if (entity == null) return null;
        SalesIssueDTO dto = new SalesIssueDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setEntryDate(entity.getEntryDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setTransactionDate(entity.getTransactionDate());
        dto.setDescription(entity.getDescription());
        dto.setRemark(entity.getRemark());
        dto.setNoVatTransactionStatus(entity.getNoVatTransactionStatus());
        dto.setManualCalculateStatus(entity.getManualCalculateStatus());
        dto.setVatIncludedType(entity.getVatIncludedType());
        dto.setAddressShipTo(entity.getAddressShipTo());
        dto.setExternalId(entity.getExternalId());
        dto.setAddressInvoice(entity.getAddressInvoice());
        dto.setAccountName(entity.getAccountName());
        dto.setAccountEmail(entity.getAccountEmail());
        dto.setAccountWebsite(entity.getAccountWebsite());
        dto.setAccountPhoneNo(entity.getAccountPhoneNo());
        dto.setAccountFaxNo(entity.getAccountFaxNo());
        dto.setAccountContactName(entity.getAccountContactName());
        dto.setAccountContactPhoneNo(entity.getAccountContactPhoneNo());
        dto.setAmount(entity.getAmount());
        dto.setTotalProductAmountNoVat(entity.getTotalProductAmountNoVat());
        dto.setTotalProductAmountWithVat(entity.getTotalProductAmountWithVat());
        dto.setMasterDiscountAmount(entity.getMasterDiscountAmount());
        dto.setTotalDiscountAmount(entity.getTotalDiscountAmount());
        dto.setTotalTransportationAmount(entity.getTotalTransportationAmount());
        dto.setTotalTransportationAmount2(entity.getTotalTransportationAmount2());
        dto.setTotalVatAmount(entity.getTotalVatAmount());
        dto.setSubTotalAmount(entity.getSubTotalAmount());
        dto.setNetTotalAmount(entity.getNetTotalAmount());
        dto.setTotalAmount(entity.getTotalAmount());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getBranch() != null) {
            dto.setBranchObjectId(entity.getBranch().getObjectId());
            dto.setBranchId(entity.getBranch().getTransactionId());
        }
        if (entity.getEnteredUser() != null) {
            dto.setEnteredUserObjectId(entity.getEnteredUser().getObjectId());
            dto.setEnteredUserId(entity.getEnteredUser().getTransactionId());
        }
        if (entity.getAssignedToSalesTeam() != null) {
            dto.setAssignedToSalesTeamObjectId(entity.getAssignedToSalesTeam().getObjectId());
            dto.setAssignedToSalesTeamId(entity.getAssignedToSalesTeam().getTransactionId());
        }
        if (entity.getAssignedToSalesPerson() != null) {
            dto.setAssignedToSalesPersonObjectId(entity.getAssignedToSalesPerson().getObjectId());
            dto.setAssignedToSalesPersonId(entity.getAssignedToSalesPerson().getTransactionId());
        }
        if (entity.getAccount() != null) {
            dto.setAccountObjectId(entity.getAccount().getObjectId());
            dto.setAccountId(entity.getAccount().getTransactionId());
        }
        if (entity.getContactPerson() != null) {
            dto.setContactPersonObjectId(entity.getContactPerson().getObjectId());
            dto.setContactPersonId(entity.getContactPerson().getTransactionId());
        }
        if (entity.getWorkflowTransaction() != null) {
            dto.setWorkflowTransactionObjectId(entity.getWorkflowTransaction().getObjectId());
            if (entity.getWorkflowTransaction().getCurrentWorkflowState() != null) {
                dto.setCurrentWorkflowStateId(
                    entity.getWorkflowTransaction().getCurrentWorkflowState().getTransactionId()
                );
            }
        }
        
        if (entity.getFromWarehouse() != null) {
            dto.setFromWarehouseObjectId(entity.getFromWarehouse().getObjectId());
            dto.setFromWarehouseId(entity.getFromWarehouse().getTransactionId());
        }
        if (entity.getTransactionSource() != null) {
            dto.setTransactionSourceObjectId(entity.getTransactionSource().getObjectId());
            dto.setTransactionSourceId(entity.getTransactionSource().getTransactionId());
        }
        if (entity.getTransactionType() != null) {
            dto.setTransactionTypeObjectId(entity.getTransactionType().getObjectId());
            dto.setTransactionTypeId(entity.getTransactionType().getTransactionId());
        }
        if (entity.getVat() != null) {
            dto.setVatObjectId(entity.getVat().getObjectId());
            dto.setVatId(entity.getVat().getTransactionId());
            dto.setVatRate(entity.getVat().getRate());
        }
        if (entity.getPaymentMethod() != null) {
            dto.setPaymentMethodObjectId(entity.getPaymentMethod().getObjectId());
            dto.setPaymentMethodId(entity.getPaymentMethod().getTransactionId());
        }
        if (entity.getPaymentTerm() != null) {
            dto.setPaymentTermObjectId(entity.getPaymentTerm().getObjectId());
            dto.setPaymentTermId(entity.getPaymentTerm().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSetObjectId(entity.getPostingAnalysisCodeSet().getObjectId());
            dto.setPostingAnalysisCodeSetId(entity.getPostingAnalysisCodeSet().getTransactionId());
        }
        return dto;
    }

    public static SalesIssueDTO programanalysisgroup(SalesIssue entity) {

        if (entity == null) return null;
        SalesIssueDTO dto = SalesIssueMapper.toDTO(entity);

        if (entity.getSalesIssueDetails() != null) {
            dto.setSalesIssueDetails(
                entity.getSalesIssueDetails().stream()
                    .map(SalesIssueDetailMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSet(
                PostingAnalysisCodeSetMapper.toDTOWithDetails(entity.getPostingAnalysisCodeSet())
            );
        }
        
        return dto;
    }

    public static SalesIssue toEntity(SalesIssueDTO dto) {
        if (dto == null) return null;
        SalesIssue entity = new SalesIssue();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setEntryDate(dto.getEntryDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setTransactionDate(dto.getTransactionDate());
        entity.setDescription(dto.getDescription());
        entity.setRemark(dto.getRemark());
        entity.setNoVatTransactionStatus(dto.getNoVatTransactionStatus());
        entity.setManualCalculateStatus(dto.getManualCalculateStatus());
        entity.setVatIncludedType(dto.getVatIncludedType());
        entity.setAddressShipTo(dto.getAddressShipTo());
        entity.setExternalId(dto.getExternalId());
        entity.setAddressInvoice(dto.getAddressInvoice());
        entity.setAccountName(dto.getAccountName());
        entity.setAccountEmail(dto.getAccountEmail());
        entity.setAccountWebsite(dto.getAccountWebsite());
        entity.setAccountPhoneNo(dto.getAccountPhoneNo());
        entity.setAccountFaxNo(dto.getAccountFaxNo());
        entity.setAccountContactName(dto.getAccountContactName());
        entity.setAccountContactPhoneNo(dto.getAccountContactPhoneNo());
        entity.setAmount(dto.getAmount());
        entity.setTotalProductAmountNoVat(dto.getTotalProductAmountNoVat());
        entity.setTotalProductAmountWithVat(dto.getTotalProductAmountWithVat());
        entity.setMasterDiscountAmount(dto.getMasterDiscountAmount());
        entity.setTotalDiscountAmount(dto.getTotalDiscountAmount());
        entity.setTotalTransportationAmount(dto.getTotalTransportationAmount());
        entity.setTotalTransportationAmount2(dto.getTotalTransportationAmount2());
        entity.setTotalVatAmount(dto.getTotalVatAmount());
        entity.setSubTotalAmount(dto.getSubTotalAmount());
        entity.setNetTotalAmount(dto.getNetTotalAmount());
        entity.setTotalAmount(dto.getTotalAmount());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getBranchObjectId()).orElse(null);
            entity.setBranch(obj);
        }
        if (dto.getEnteredUserObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            User obj = userRepository.findByObjectId(companyObjectId, dto.getEnteredUserObjectId()).orElse(null);
            entity.setEnteredUser(obj);
        }
        if (dto.getAssignedToSalesTeamObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesTeam obj = salesTeamRepository.findByObjectId(companyObjectId, dto.getAssignedToSalesTeamObjectId()).orElse(null);
            entity.setAssignedToSalesTeam(obj);
        }
        if (dto.getAssignedToSalesPersonObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesPerson obj = salesPersonRepository.findByObjectId(companyObjectId, dto.getAssignedToSalesPersonObjectId()).orElse(null);
            entity.setAssignedToSalesPerson(obj);
        }
        if (dto.getAccountObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Account obj = accountRepository.findByObjectId(companyObjectId, dto.getAccountObjectId()).orElse(null);
            entity.setAccount(obj);
        }
        if (dto.getContactPersonObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            ContactPerson obj = contactPersonRepository.findByObjectId(companyObjectId, dto.getContactPersonObjectId()).orElse(null);
            entity.setContactPerson(obj);
        }
        if (dto.getWorkflowTransactionObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            WorkflowTransaction obj = workflowTransactionRepository.findByObjectId(companyObjectId, dto.getWorkflowTransactionObjectId()).orElse(null);
            entity.setWorkflowTransaction(obj);
        }
        if (dto.getFromWarehouseObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Warehouse obj = warehouseRepository.findByObjectId(companyObjectId, dto.getFromWarehouseObjectId()).orElse(null);
            entity.setFromWarehouse(obj);
        }
        if (dto.getTransactionSourceObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            TransactionSource obj = transactionSourceRepository.findByObjectId(companyObjectId, dto.getTransactionSourceObjectId()).orElse(null);
            entity.setTransactionSource(obj);
        }
        if (dto.getTransactionTypeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            TransactionType obj = transactionTypeRepository.findByObjectId(companyObjectId, dto.getTransactionTypeObjectId()).orElse(null);
            entity.setTransactionType(obj);
        }
        if (dto.getVatObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Vat obj = vatRepository.findByObjectId(companyObjectId, dto.getVatObjectId()).orElse(null);
            entity.setVat(obj);
        }
        if (dto.getPaymentMethodObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getPaymentMethodObjectId()).orElse(null);
            entity.setPaymentMethod(obj);
        }
        if (dto.getPaymentTermObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getPaymentTermObjectId()).orElse(null);
            entity.setPaymentTerm(obj);
        }
        
        if (dto.getPostingAnalysisCodeSet() != null) {
            // Create or update PostingAnalysisCodeSet from embedded DTO
            PostingAnalysisCodeSet postingAnalysisCodeSet = PostingAnalysisCodeSetMapper.toEntity(dto.getPostingAnalysisCodeSet());
            entity.setPostingAnalysisCodeSet(postingAnalysisCodeSet);
        } else if (dto.getPostingAnalysisCodeSetObjectId() != null) {
            // Fallback: lookup existing by objectId
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository
                .findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetObjectId())
                .orElse(null);
            entity.setPostingAnalysisCodeSet(obj);
        }
        
        if (dto.getSalesIssueDetails() != null) {
            Set<SalesIssueDetail> children = new HashSet<>();
            for (SalesIssueDetailDTO d : dto.getSalesIssueDetails()) {
                children.add(SalesIssueDetailMapper.toEntity(d));
            }
            entity.setSalesIssueDetails(children);
        }
        return entity;
    }
}
