package demo.jumroen.myapp.gl;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class PostingAnalysisCodeSetMapper {

	private static AnalysisCodeRepository analysisCodeRepository;

	public PostingAnalysisCodeSetMapper(AnalysisCodeRepository analysisCodeRepository) {
		PostingAnalysisCodeSetMapper.analysisCodeRepository = analysisCodeRepository;
	}

	public static PostingAnalysisCodeSetDTO toDTO(PostingAnalysisCodeSet entity) {
		if (entity == null)
			return null;
		PostingAnalysisCodeSetDTO dto = new PostingAnalysisCodeSetDTO();

		dto.setObjectId(entity.getObjectId());
		dto.setTransactionId(entity.getTransactionId());
		dto.setDescription(entity.getDescription());
		if (entity.getCompany() != null) {
			dto.setCompanyObjectId(entity.getCompany().getObjectId());
			dto.setCompanyId(entity.getCompany().getShortName());
		}
		return dto;
	}

	public static PostingAnalysisCodeSetDTO toDTOWithDetails(PostingAnalysisCodeSet entity) {
		if (entity == null)
			return null;
		PostingAnalysisCodeSetDTO dto = PostingAnalysisCodeSetMapper.toDTO(entity);

		if (entity.getAnalysisCodes() != null) {
			dto.setAnalysisCodes(entity.getAnalysisCodes().stream().map(AnalysisCodeMapper::toDTO).collect(Collectors.toSet()));
		}
		return dto;
	}

	public static PostingAnalysisCodeSet toEntity(PostingAnalysisCodeSetDTO dto) {
		if (dto == null)
			return null;

		PostingAnalysisCodeSet entity = new PostingAnalysisCodeSet();
		Company company = MyHelper.getActiveCompany();

		entity.setObjectId(dto.getObjectId());
		entity.setTransactionId(dto.getTransactionId());
		entity.setDescription(dto.getDescription());
		entity.setCompany(company);

		// ✅ Map AnalysisCodes - lookup existing entities by objectId
		if (dto.getAnalysisCodes() != null && !dto.getAnalysisCodes().isEmpty()) {
			String companyObjectId = MyHelper.getActiveCompanyId();
			Set<AnalysisCode> linkedEntities = new LinkedHashSet<>();

			for (AnalysisCodeDTO acDto : dto.getAnalysisCodes()) {
				if (acDto.getObjectId() != null) {
					// Lookup existing AnalysisCode by objectId
					AnalysisCode ac = analysisCodeRepository.findByObjectId(companyObjectId, acDto.getObjectId()).orElse(null);
					if (ac != null) {
						linkedEntities.add(ac);
					}
				}
			}
			entity.setAnalysisCodes(linkedEntities);
		}

		return entity;
	}
}