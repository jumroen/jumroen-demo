package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.AccountRepository;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gf.UserRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.wf.WorkflowTransaction;
import demo.jumroen.myapp.wf.WorkflowTransactionRepository;

@Component
public class VatDocumentMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static UserRepository userRepository;
    private static WorkflowTransactionRepository workflowTransactionRepository;
    private static VatRepository vatRepository;
    private static AccountRepository accountRepository;

    public VatDocumentMapper(AnalysisCodeRepository analysisCodeRepository, UserRepository userRepository, WorkflowTransactionRepository workflowTransactionRepository, VatRepository vatRepository, AccountRepository accountRepository) {
        VatDocumentMapper.analysisCodeRepository = analysisCodeRepository;
        VatDocumentMapper.userRepository = userRepository;
        VatDocumentMapper.workflowTransactionRepository = workflowTransactionRepository;
        VatDocumentMapper.vatRepository = vatRepository;
        VatDocumentMapper.accountRepository = accountRepository;
    }

    public static VatDocumentDTO toDTO(VatDocument entity) {
        if (entity == null) return null;
        VatDocumentDTO dto = new VatDocumentDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setJournalId(entity.getJournalId());
        dto.setExternalId(entity.getExternalId());
        dto.setTaxId(entity.getTaxId());
        dto.setEntryDate(entity.getEntryDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setTransactionDate(entity.getTransactionDate());
        dto.setDocumentDate(entity.getDocumentDate());
        dto.setName(entity.getName());
        dto.setAddress(entity.getAddress());
        dto.setVatType(entity.getVatType());
        dto.setVatRefundable(entity.getVatRefundable());
        dto.setTransactionAmount(entity.getTransactionAmount());
        dto.setVatRate(entity.getVatRate());
        dto.setVatAmount(entity.getVatAmount());
        dto.setBaseAmount(entity.getBaseAmount());
        dto.setAverageRate(entity.getAverageRate());
        dto.setAverageAmount(entity.getAverageAmount());
        dto.setDescription(entity.getDescription());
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
        if (entity.getWorkflowTransaction() != null) {
            dto.setWorkflowTransactionObjectId(entity.getWorkflowTransaction().getObjectId());
        }
        if (entity.getVat() != null) {
            dto.setVatObjectId(entity.getVat().getObjectId());
            dto.setVatId(entity.getVat().getTransactionId());
        }
        if (entity.getAccount() != null) {
            dto.setAccountObjectId(entity.getAccount().getObjectId());
            dto.setAccountId(entity.getAccount().getTransactionId());
        }
        return dto;
    }

    public static VatDocumentDTO toDTOWithDetails(VatDocument entity) {

        if (entity == null) return null;
        VatDocumentDTO dto = VatDocumentMapper.toDTO(entity);

        return dto;
    }

    public static VatDocument toEntity(VatDocumentDTO dto) {
        if (dto == null) return null;
        VatDocument entity = new VatDocument();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setJournalId(dto.getJournalId());
        entity.setExternalId(dto.getExternalId());
        entity.setTaxId(dto.getTaxId());
        entity.setEntryDate(dto.getEntryDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setTransactionDate(dto.getTransactionDate());
        entity.setDocumentDate(dto.getDocumentDate());
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setVatType(dto.getVatType());
        entity.setVatRefundable(dto.getVatRefundable());
        entity.setTransactionAmount(dto.getTransactionAmount());
        entity.setVatRate(dto.getVatRate());
        entity.setVatAmount(dto.getVatAmount());
        entity.setBaseAmount(dto.getBaseAmount());
        entity.setAverageRate(dto.getAverageRate());
        entity.setAverageAmount(dto.getAverageAmount());
        entity.setDescription(dto.getDescription());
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
        if (dto.getWorkflowTransactionObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            WorkflowTransaction obj = workflowTransactionRepository.findByObjectId(companyObjectId, dto.getWorkflowTransactionObjectId()).orElse(null);
            entity.setWorkflowTransaction(obj);
        }
        if (dto.getVatObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Vat obj = vatRepository.findByObjectId(companyObjectId, dto.getVatObjectId()).orElse(null);
            entity.setVat(obj);
        }
        if (dto.getAccountObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Account obj = accountRepository.findByObjectId(companyObjectId, dto.getAccountObjectId()).orElse(null);
            entity.setAccount(obj);
        }
        return entity;
    }
}
