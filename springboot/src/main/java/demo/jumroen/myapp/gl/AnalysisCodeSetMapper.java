package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class AnalysisCodeSetMapper {

    private static AnalysisCodeRepository analysisCodeRepository;

    public AnalysisCodeSetMapper(AnalysisCodeRepository analysisCodeRepository) {
        AnalysisCodeSetMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static AnalysisCodeSetDTO toDTO(AnalysisCodeSet entity) {
        if (entity == null) return null;
        AnalysisCodeSetDTO dto = new AnalysisCodeSetDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static AnalysisCodeSetDTO toDTOWithDetails(AnalysisCodeSet entity) {

        if (entity == null) return null;
        AnalysisCodeSetDTO dto = AnalysisCodeSetMapper.toDTO(entity);

        if (entity.getAnalysisCodes() != null) {
            dto.setAnalysisCodes(
                entity.getAnalysisCodes().stream()
                    .map(AnalysisCodeMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static AnalysisCodeSet toEntity(AnalysisCodeSetDTO dto) {
        if (dto == null) return null;
        AnalysisCodeSet entity = new AnalysisCodeSet();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getAnalysisCodes() != null) {
            Set<AnalysisCode> linkedEntities = new HashSet<>();
            for (AnalysisCodeDTO d : dto.getAnalysisCodes()) {
                linkedEntities.add(AnalysisCodeMapper.toEntity(d));
            }
            entity.setAnalysisCodes(linkedEntities);
        }
        return entity;
    }
}
