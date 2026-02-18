package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;

@Component
public class AccountGroupMapper {

    private static AccountGroupRepository accountGroupRepository;
    private static PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;

    public AccountGroupMapper(AccountGroupRepository accountGroupRepository, PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository) {
        AccountGroupMapper.accountGroupRepository = accountGroupRepository;
        AccountGroupMapper.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
    }

    public static AccountGroupDTO toDTO(AccountGroup entity) {
        if (entity == null) return null;
        AccountGroupDTO dto = new AccountGroupDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getParentAccountGroup() != null) {
            dto.setParentAccountGroupObjectId(entity.getParentAccountGroup().getObjectId());
            dto.setParentAccountGroupId(entity.getParentAccountGroup().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSetObjectId(entity.getPostingAnalysisCodeSet().getObjectId());
            dto.setPostingAnalysisCodeSetId(entity.getPostingAnalysisCodeSet().getTransactionId());
        }
        return dto;
    }

    public static AccountGroupDTO toDTOWithDetails(AccountGroup entity) {

        if (entity == null) return null;
        AccountGroupDTO dto = AccountGroupMapper.toDTO(entity);

        return dto;
    }

    public static AccountGroup toEntity(AccountGroupDTO dto) {
        if (dto == null) return null;
        AccountGroup entity = new AccountGroup();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getParentAccountGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AccountGroup obj = accountGroupRepository.findByObjectId(companyObjectId, dto.getParentAccountGroupObjectId()).orElse(null);
            entity.setParentAccountGroup(obj);
        }
        if (dto.getPostingAnalysisCodeSetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSet(obj);
        }
        return entity;
    }
}
