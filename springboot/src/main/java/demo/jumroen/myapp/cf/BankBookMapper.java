package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;

@Component
public class BankBookMapper {

    private static MasterItemRepository masterItemRepository;
    private static AnalysisCodeRepository analysisCodeRepository;
    private static PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;

    public BankBookMapper(MasterItemRepository masterItemRepository, AnalysisCodeRepository analysisCodeRepository, PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository) {
        BankBookMapper.masterItemRepository = masterItemRepository;
        BankBookMapper.analysisCodeRepository = analysisCodeRepository;
        BankBookMapper.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
    }

    public static BankBookDTO toDTO(BankBook entity) {
        if (entity == null) return null;
        BankBookDTO dto = new BankBookDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setBankBookName(entity.getBankBookName());
        dto.setEnableStatus(entity.getEnableStatus());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getBank() != null) {
            dto.setBankObjectId(entity.getBank().getObjectId());
            dto.setBankId(entity.getBank().getTransactionId());
        }
        if (entity.getBankBranch() != null) {
            dto.setBankBranchObjectId(entity.getBankBranch().getObjectId());
            dto.setBankBranchId(entity.getBankBranch().getTransactionId());
        }
        if (entity.getBankBookType() != null) {
            dto.setBankBookTypeObjectId(entity.getBankBookType().getObjectId());
            dto.setBankBookTypeId(entity.getBankBookType().getTransactionId());
        }
        if (entity.getAnalysisCode() != null) {
            dto.setAnalysisCodeObjectId(entity.getAnalysisCode().getObjectId());
            dto.setAnalysisCodeId(entity.getAnalysisCode().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSetObjectId(entity.getPostingAnalysisCodeSet().getObjectId());
            dto.setPostingAnalysisCodeSetId(entity.getPostingAnalysisCodeSet().getTransactionId());
        }
        return dto;
    }

    public static BankBookDTO toDTOWithDetails(BankBook entity) {

        if (entity == null) return null;
        BankBookDTO dto = BankBookMapper.toDTO(entity);

        return dto;
    }

    public static BankBook toEntity(BankBookDTO dto) {
        if (dto == null) return null;
        BankBook entity = new BankBook();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setBankBookName(dto.getBankBookName());
        entity.setEnableStatus(dto.getEnableStatus());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getBankObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getBankObjectId()).orElse(null);
            entity.setBank(obj);
        }
        if (dto.getBankBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getBankBranchObjectId()).orElse(null);
            entity.setBankBranch(obj);
        }
        if (dto.getBankBookTypeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getBankBookTypeObjectId()).orElse(null);
            entity.setBankBookType(obj);
        }
        if (dto.getAnalysisCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeObjectId()).orElse(null);
            entity.setAnalysisCode(obj);
        }
        if (dto.getPostingAnalysisCodeSetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSet(obj);
        }
        return entity;
    }
}
