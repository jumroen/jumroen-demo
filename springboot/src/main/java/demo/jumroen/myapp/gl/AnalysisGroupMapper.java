package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class AnalysisGroupMapper {

    private static AnalysisGroupRepository analysisGroupRepository;
    private static AnalysisCodeRepository analysisCodeRepository;

    public AnalysisGroupMapper(AnalysisGroupRepository analysisGroupRepository, AnalysisCodeRepository analysisCodeRepository) {
        AnalysisGroupMapper.analysisGroupRepository = analysisGroupRepository;
        AnalysisGroupMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static AnalysisGroupDTO toDTO(AnalysisGroup entity) {
        if (entity == null) return null;
        AnalysisGroupDTO dto = new AnalysisGroupDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setDescription2(entity.getDescription2());
        dto.setStatus(entity.getStatus());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getParentAnalysisGroup() != null) {
            dto.setParentAnalysisGroupObjectId(entity.getParentAnalysisGroup().getObjectId());
            dto.setParentAnalysisGroupId(entity.getParentAnalysisGroup().getTransactionId());
        }
        return dto;
    }

    public static AnalysisGroupDTO toDTOWithDetails(AnalysisGroup entity) {

        if (entity == null) return null;
        AnalysisGroupDTO dto = AnalysisGroupMapper.toDTO(entity);

        if (entity.getAnalysisCodes() != null) {
            dto.setAnalysisCodes(
                entity.getAnalysisCodes().stream()
                    .map(AnalysisCodeMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static AnalysisGroup toEntity(AnalysisGroupDTO dto) {
        if (dto == null) return null;
        AnalysisGroup entity = new AnalysisGroup();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setDescription2(dto.getDescription2());
        entity.setStatus(dto.getStatus());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getParentAnalysisGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisGroup obj = analysisGroupRepository.findByObjectId(companyObjectId, dto.getParentAnalysisGroupObjectId()).orElse(null);
            entity.setParentAnalysisGroup(obj);
        }
        if (dto.getAnalysisCodes() != null) {
            Set<AnalysisCode> children = new HashSet<>();
            for (AnalysisCodeDTO d : dto.getAnalysisCodes()) {
                children.add(AnalysisCodeMapper.toEntity(d));
            }
            entity.setAnalysisCodes(children);
        }
        return entity;
    }
}
