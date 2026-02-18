package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.wf.WorkflowTransaction;
import demo.jumroen.myapp.wf.WorkflowTransactionRepository;

@Component
public class WithholdingTaxSlipMapper {

    private static WorkflowTransactionRepository workflowTransactionRepository;

    public WithholdingTaxSlipMapper(WorkflowTransactionRepository workflowTransactionRepository) {
        WithholdingTaxSlipMapper.workflowTransactionRepository = workflowTransactionRepository;
    }

    public static WithholdingTaxSlipDTO toDTO(WithholdingTaxSlip entity) {
        if (entity == null) return null;
        WithholdingTaxSlipDTO dto = new WithholdingTaxSlipDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setEntryDate(entity.getEntryDate());
        dto.setTransactionDate(entity.getTransactionDate());
        dto.setPostedDate(entity.getPostedDate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getWorkflowTransaction() != null) {
            dto.setWorkflowTransactionObjectId(entity.getWorkflowTransaction().getObjectId());
        }
        return dto;
    }

    public static WithholdingTaxSlipDTO toDTOWithDetails(WithholdingTaxSlip entity) {

        if (entity == null) return null;
        WithholdingTaxSlipDTO dto = WithholdingTaxSlipMapper.toDTO(entity);

        return dto;
    }

    public static WithholdingTaxSlip toEntity(WithholdingTaxSlipDTO dto) {
        if (dto == null) return null;
        WithholdingTaxSlip entity = new WithholdingTaxSlip();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());
        entity.setEntryDate(dto.getEntryDate());
        entity.setTransactionDate(dto.getTransactionDate());
        entity.setPostedDate(dto.getPostedDate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getWorkflowTransactionObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            WorkflowTransaction obj = workflowTransactionRepository.findByObjectId(companyObjectId, dto.getWorkflowTransactionObjectId()).orElse(null);
            entity.setWorkflowTransaction(obj);
        }
        return entity;
    }
}
