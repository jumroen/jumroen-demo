package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class AnalysisCodeMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static AnalysisGroupRepository analysisGroupRepository;

    public AnalysisCodeMapper(AnalysisCodeRepository analysisCodeRepository, AnalysisGroupRepository analysisGroupRepository) {
        AnalysisCodeMapper.analysisCodeRepository = analysisCodeRepository;
        AnalysisCodeMapper.analysisGroupRepository = analysisGroupRepository;
    }

    public static AnalysisCodeDTO toDTO(AnalysisCode entity) {
        if (entity == null) return null;
        AnalysisCodeDTO dto = new AnalysisCodeDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setDescription2(entity.getDescription2());
        dto.setStatus(entity.getStatus());
        dto.setChartOfAccountType(entity.getChartOfAccountType());
        dto.setAllowManualPostStatus(entity.getAllowManualPostStatus());
        dto.setAllowSystemPostStatus(entity.getAllowSystemPostStatus());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getParentAnalysisCode() != null) {
            dto.setParentAnalysisCodeObjectId(entity.getParentAnalysisCode().getObjectId());
            dto.setParentAnalysisCodeId(entity.getParentAnalysisCode().getTransactionId());
        }
        if (entity.getAnalysisGroup() != null) {
            dto.setAnalysisGroupObjectId(entity.getAnalysisGroup().getObjectId());
            dto.setAnalysisGroupId(entity.getAnalysisGroup().getTransactionId());
        }
        return dto;
    }

    public static AnalysisCodeDTO toDTOWithDetails(AnalysisCode entity) {

        if (entity == null) return null;
        AnalysisCodeDTO dto = AnalysisCodeMapper.toDTO(entity);

        return dto;
    }

    public static AnalysisCode toEntity(AnalysisCodeDTO dto) {
        if (dto == null) return null;
        AnalysisCode entity = new AnalysisCode();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setDescription2(dto.getDescription2());
        entity.setStatus(dto.getStatus());
        entity.setChartOfAccountType(dto.getChartOfAccountType());
        entity.setAllowManualPostStatus(dto.getAllowManualPostStatus());
        entity.setAllowSystemPostStatus(dto.getAllowSystemPostStatus());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getParentAnalysisCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getParentAnalysisCodeObjectId()).orElse(null);
            entity.setParentAnalysisCode(obj);
        }
        if (dto.getAnalysisGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisGroup obj = analysisGroupRepository.findByObjectId(companyObjectId, dto.getAnalysisGroupObjectId()).orElse(null);
            entity.setAnalysisGroup(obj);
        }
        return entity;
    }
}
