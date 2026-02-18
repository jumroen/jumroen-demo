package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class WithholdingTaxMapper {

    private static AnalysisCodeRepository analysisCodeRepository;

    public WithholdingTaxMapper(AnalysisCodeRepository analysisCodeRepository) {
        WithholdingTaxMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static WithholdingTaxDTO toDTO(WithholdingTax entity) {
        if (entity == null) return null;
        WithholdingTaxDTO dto = new WithholdingTaxDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setType(entity.getType());
        dto.setDescription(entity.getDescription());
        dto.setRate(entity.getRate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getAccountCodeReceivable() != null) {
            dto.setAccountCodeReceivableObjectId(entity.getAccountCodeReceivable().getObjectId());
            dto.setAccountCodeReceivableId(entity.getAccountCodeReceivable().getTransactionId());
        }
        if (entity.getAccountCodePayable() != null) {
            dto.setAccountCodePayableObjectId(entity.getAccountCodePayable().getObjectId());
            dto.setAccountCodePayableId(entity.getAccountCodePayable().getTransactionId());
        }
        return dto;
    }

    public static WithholdingTaxDTO toDTOWithDetails(WithholdingTax entity) {

        if (entity == null) return null;
        WithholdingTaxDTO dto = WithholdingTaxMapper.toDTO(entity);

        return dto;
    }

    public static WithholdingTax toEntity(WithholdingTaxDTO dto) {
        if (dto == null) return null;
        WithholdingTax entity = new WithholdingTax();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setType(dto.getType());
        entity.setDescription(dto.getDescription());
        entity.setRate(dto.getRate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getAccountCodeReceivableObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAccountCodeReceivableObjectId()).orElse(null);
            entity.setAccountCodeReceivable(obj);
        }
        if (dto.getAccountCodePayableObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAccountCodePayableObjectId()).orElse(null);
            entity.setAccountCodePayable(obj);
        }
        return entity;
    }
}
