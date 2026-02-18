package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;

@Component
public class SalesTeamMapper {

    private static SalesPersonRepository salesPersonRepository;

    public SalesTeamMapper(SalesPersonRepository salesPersonRepository) {
        SalesTeamMapper.salesPersonRepository = salesPersonRepository;
    }

    public static SalesTeamDTO toDTO(SalesTeam entity) {
        if (entity == null) return null;
        SalesTeamDTO dto = new SalesTeamDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setProductPriceLevel(entity.getProductPriceLevel());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static SalesTeamDTO toDTOWithDetails(SalesTeam entity) {

        if (entity == null) return null;
        SalesTeamDTO dto = SalesTeamMapper.toDTO(entity);

        if (entity.getSalesPersons() != null) {
            dto.setSalesPersons(
                entity.getSalesPersons().stream()
                    .map(SalesPersonMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static SalesTeam toEntity(SalesTeamDTO dto) {
        if (dto == null) return null;
        SalesTeam entity = new SalesTeam();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setProductPriceLevel(dto.getProductPriceLevel());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getSalesPersons() != null) {
            Set<SalesPerson> children = new HashSet<>();
            for (SalesPersonDTO d : dto.getSalesPersons()) {
                children.add(SalesPersonMapper.toEntity(d));
            }
            entity.setSalesPersons(children);
        }
        return entity;
    }
}
