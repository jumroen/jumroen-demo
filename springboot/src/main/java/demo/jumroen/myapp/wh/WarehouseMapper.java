package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class WarehouseMapper {

    private static AnalysisCodeRepository analysisCodeRepository;

    public WarehouseMapper(AnalysisCodeRepository analysisCodeRepository) {
        WarehouseMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static WarehouseDTO toDTO(Warehouse entity) {
        if (entity == null) return null;
        WarehouseDTO dto = new WarehouseDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setAddress(entity.getAddress());
        dto.setActiveStatus(entity.getActiveStatus());
        dto.setNoVatTransactionStatus(entity.getNoVatTransactionStatus());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setModifiedDate(entity.getModifiedDate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getBranch() != null) {
            dto.setBranchObjectId(entity.getBranch().getObjectId());
            dto.setBranchId(entity.getBranch().getTransactionId());
        }
        return dto;
    }

    public static WarehouseDTO toDTOWithDetails(Warehouse entity) {

        if (entity == null) return null;
        WarehouseDTO dto = WarehouseMapper.toDTO(entity);

        return dto;
    }

    public static Warehouse toEntity(WarehouseDTO dto) {
        if (dto == null) return null;
        Warehouse entity = new Warehouse();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setAddress(dto.getAddress());
        entity.setActiveStatus(dto.getActiveStatus());
        entity.setNoVatTransactionStatus(dto.getNoVatTransactionStatus());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setModifiedDate(dto.getModifiedDate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getBranchObjectId()).orElse(null);
            entity.setBranch(obj);
        }
        return entity;
    }
}
