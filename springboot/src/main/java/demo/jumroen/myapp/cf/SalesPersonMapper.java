package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gf.UserRepository;

@Component
public class SalesPersonMapper {

    private static SalesTeamRepository salesTeamRepository;
    private static UserRepository userRepository;

    public SalesPersonMapper(SalesTeamRepository salesTeamRepository, UserRepository userRepository) {
        SalesPersonMapper.salesTeamRepository = salesTeamRepository;
        SalesPersonMapper.userRepository = userRepository;
    }

    public static SalesPersonDTO toDTO(SalesPerson entity) {
        if (entity == null) return null;
        SalesPersonDTO dto = new SalesPersonDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setDefaultSalesPersonStatus(entity.getDefaultSalesPersonStatus());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setTeamAdminStatus(entity.getTeamAdminStatus());
        dto.setTeamLeadStatus(entity.getTeamLeadStatus());
        dto.setVisibleStatus(entity.getVisibleStatus());
        dto.setProductPriceLevel(entity.getProductPriceLevel());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getSalesTeam() != null) {
            dto.setSalesTeamObjectId(entity.getSalesTeam().getObjectId());
            dto.setSalesTeamId(entity.getSalesTeam().getTransactionId());
        }
        if (entity.getUser() != null) {
            dto.setUserObjectId(entity.getUser().getObjectId());
            dto.setUserId(entity.getUser().getTransactionId());
        }
        return dto;
    }

    public static SalesPersonDTO toDTOWithDetails(SalesPerson entity) {

        if (entity == null) return null;
        SalesPersonDTO dto = SalesPersonMapper.toDTO(entity);

        return dto;
    }

    public static SalesPerson toEntity(SalesPersonDTO dto) {
        if (dto == null) return null;
        SalesPerson entity = new SalesPerson();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setDefaultSalesPersonStatus(dto.getDefaultSalesPersonStatus());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setTeamAdminStatus(dto.getTeamAdminStatus());
        entity.setTeamLeadStatus(dto.getTeamLeadStatus());
        entity.setVisibleStatus(dto.getVisibleStatus());
        entity.setProductPriceLevel(dto.getProductPriceLevel());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getSalesTeamObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesTeam obj = salesTeamRepository.findByObjectId(companyObjectId, dto.getSalesTeamObjectId()).orElse(null);
            entity.setSalesTeam(obj);
        }
        if (dto.getUserObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            User obj = userRepository.findByObjectId(companyObjectId, dto.getUserObjectId()).orElse(null);
            entity.setUser(obj);
        }
        return entity;
    }
}
