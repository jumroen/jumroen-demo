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
public class WithholdingTaxDocumentMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static UserRepository userRepository;
    private static WorkflowTransactionRepository workflowTransactionRepository;
    private static AccountRepository accountRepository;
    private static WithholdingTaxRepository withholdingTaxRepository;
    private static WithholdingTaxFormRepository withholdingTaxFormRepository;

    public WithholdingTaxDocumentMapper(AnalysisCodeRepository analysisCodeRepository, UserRepository userRepository, WorkflowTransactionRepository workflowTransactionRepository, AccountRepository accountRepository, WithholdingTaxRepository withholdingTaxRepository, WithholdingTaxFormRepository withholdingTaxFormRepository) {
        WithholdingTaxDocumentMapper.analysisCodeRepository = analysisCodeRepository;
        WithholdingTaxDocumentMapper.userRepository = userRepository;
        WithholdingTaxDocumentMapper.workflowTransactionRepository = workflowTransactionRepository;
        WithholdingTaxDocumentMapper.accountRepository = accountRepository;
        WithholdingTaxDocumentMapper.withholdingTaxRepository = withholdingTaxRepository;
        WithholdingTaxDocumentMapper.withholdingTaxFormRepository = withholdingTaxFormRepository;
    }

    public static WithholdingTaxDocumentDTO toDTO(WithholdingTaxDocument entity) {
        if (entity == null) return null;
        WithholdingTaxDocumentDTO dto = new WithholdingTaxDocumentDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setJournalId(entity.getJournalId());
        dto.setExternalId(entity.getExternalId());
        dto.setTaxId(entity.getTaxId());
        dto.setWithholdingTaxType(entity.getWithholdingTaxType());
        dto.setCondition0(entity.getCondition0());
        dto.setEntryDate(entity.getEntryDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setTransactionDate(entity.getTransactionDate());
        dto.setDocumentDate(entity.getDocumentDate());
        dto.setName(entity.getName());
        dto.setAddress(entity.getAddress());
        dto.setTransactionAmount(entity.getTransactionAmount());
        dto.setWithholdingTaxRate(entity.getWithholdingTaxRate());
        dto.setWithholdingTaxAmount(entity.getWithholdingTaxAmount());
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
        if (entity.getAccount() != null) {
            dto.setAccountObjectId(entity.getAccount().getObjectId());
            dto.setAccountId(entity.getAccount().getTransactionId());
        }
        if (entity.getWithholdingTax() != null) {
            dto.setWithholdingTaxObjectId(entity.getWithholdingTax().getObjectId());
            dto.setWithholdingTaxId(entity.getWithholdingTax().getTransactionId());
        }
        if (entity.getWithholdingTaxForm() != null) {
            dto.setWithholdingTaxFormObjectId(entity.getWithholdingTaxForm().getObjectId());
            dto.setWithholdingTaxFormId(entity.getWithholdingTaxForm().getTransactionId());
        }
        return dto;
    }

    public static WithholdingTaxDocumentDTO toDTOWithDetails(WithholdingTaxDocument entity) {

        if (entity == null) return null;
        WithholdingTaxDocumentDTO dto = WithholdingTaxDocumentMapper.toDTO(entity);

        return dto;
    }

    public static WithholdingTaxDocument toEntity(WithholdingTaxDocumentDTO dto) {
        if (dto == null) return null;
        WithholdingTaxDocument entity = new WithholdingTaxDocument();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setJournalId(dto.getJournalId());
        entity.setExternalId(dto.getExternalId());
        entity.setTaxId(dto.getTaxId());
        entity.setWithholdingTaxType(dto.getWithholdingTaxType());
        entity.setCondition0(dto.getCondition0());
        entity.setEntryDate(dto.getEntryDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setTransactionDate(dto.getTransactionDate());
        entity.setDocumentDate(dto.getDocumentDate());
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setTransactionAmount(dto.getTransactionAmount());
        entity.setWithholdingTaxRate(dto.getWithholdingTaxRate());
        entity.setWithholdingTaxAmount(dto.getWithholdingTaxAmount());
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
        if (dto.getAccountObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Account obj = accountRepository.findByObjectId(companyObjectId, dto.getAccountObjectId()).orElse(null);
            entity.setAccount(obj);
        }
        if (dto.getWithholdingTaxObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            WithholdingTax obj = withholdingTaxRepository.findByObjectId(companyObjectId, dto.getWithholdingTaxObjectId()).orElse(null);
            entity.setWithholdingTax(obj);
        }
        if (dto.getWithholdingTaxFormObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            WithholdingTaxForm obj = withholdingTaxFormRepository.findByObjectId(companyObjectId, dto.getWithholdingTaxFormObjectId()).orElse(null);
            entity.setWithholdingTaxForm(obj);
        }
        return entity;
    }
}
