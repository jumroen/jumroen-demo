package demo.jumroen.myapp.gf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class UserGroupMapper {

    public static UserGroupDTO toDTO(UserGroup entity) {
        if (entity == null) return null;
        UserGroupDTO dto = new UserGroupDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static UserGroupDTO toDTOWithDetails(UserGroup entity) {

        if (entity == null) return null;
        UserGroupDTO dto = UserGroupMapper.toDTO(entity);

        return dto;
    }

    public static UserGroup toEntity(UserGroupDTO dto) {
        if (dto == null) return null;
        UserGroup entity = new UserGroup();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        return entity;
    }
}
