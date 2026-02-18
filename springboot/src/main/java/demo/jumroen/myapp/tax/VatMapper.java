package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class VatMapper {

    private static AnalysisCodeRepository analysisCodeRepository;

    public VatMapper(AnalysisCodeRepository analysisCodeRepository) {
        VatMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static VatDTO toDTO(Vat entity) {
        if (entity == null) return null;
        VatDTO dto = new VatDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setRate(entity.getRate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getAccountCode() != null) {
            dto.setAccountCodeObjectId(entity.getAccountCode().getObjectId());
            dto.setAccountCodeId(entity.getAccountCode().getTransactionId());
        }
        if (entity.getPurchaseVatRefundAccountCode() != null) {
            dto.setPurchaseVatRefundAccountCodeObjectId(entity.getPurchaseVatRefundAccountCode().getObjectId());
            dto.setPurchaseVatRefundAccountCodeId(entity.getPurchaseVatRefundAccountCode().getTransactionId());
        }
        if (entity.getPurchaseVatNotRefundAccountCode() != null) {
            dto.setPurchaseVatNotRefundAccountCodeObjectId(entity.getPurchaseVatNotRefundAccountCode().getObjectId());
            dto.setPurchaseVatNotRefundAccountCodeId(entity.getPurchaseVatNotRefundAccountCode().getTransactionId());
        }
        if (entity.getSellVatAccountCode() != null) {
            dto.setSellVatAccountCodeObjectId(entity.getSellVatAccountCode().getObjectId());
            dto.setSellVatAccountCodeId(entity.getSellVatAccountCode().getTransactionId());
        }
        if (entity.getSellVatSuspendAccountCode() != null) {
            dto.setSellVatSuspendAccountCodeObjectId(entity.getSellVatSuspendAccountCode().getObjectId());
            dto.setSellVatSuspendAccountCodeId(entity.getSellVatSuspendAccountCode().getTransactionId());
        }
        if (entity.getPurchaseVatSuspendAccountCode() != null) {
            dto.setPurchaseVatSuspendAccountCodeObjectId(entity.getPurchaseVatSuspendAccountCode().getObjectId());
            dto.setPurchaseVatSuspendAccountCodeId(entity.getPurchaseVatSuspendAccountCode().getTransactionId());
        }
        return dto;
    }

    public static VatDTO toDTOWithDetails(Vat entity) {

        if (entity == null) return null;
        VatDTO dto = VatMapper.toDTO(entity);

        return dto;
    }

    public static Vat toEntity(VatDTO dto) {
        if (dto == null) return null;
        Vat entity = new Vat();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setRate(dto.getRate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAccountCodeObjectId()).orElse(null);
            entity.setAccountCode(obj);
        }
        if (dto.getPurchaseVatRefundAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getPurchaseVatRefundAccountCodeObjectId()).orElse(null);
            entity.setPurchaseVatRefundAccountCode(obj);
        }
        if (dto.getPurchaseVatNotRefundAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getPurchaseVatNotRefundAccountCodeObjectId()).orElse(null);
            entity.setPurchaseVatNotRefundAccountCode(obj);
        }
        if (dto.getSellVatAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getSellVatAccountCodeObjectId()).orElse(null);
            entity.setSellVatAccountCode(obj);
        }
        if (dto.getSellVatSuspendAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getSellVatSuspendAccountCodeObjectId()).orElse(null);
            entity.setSellVatSuspendAccountCode(obj);
        }
        if (dto.getPurchaseVatSuspendAccountCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getPurchaseVatSuspendAccountCodeObjectId()).orElse(null);
            entity.setPurchaseVatSuspendAccountCode(obj);
        }
        return entity;
    }
}
