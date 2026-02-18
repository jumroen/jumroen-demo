package demo.jumroen.myapp.gf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class UserMapper {

    private static UserGroupRepository userGroupRepository;
    private static AnalysisCodeRepository analysisCodeRepository;

    public UserMapper(UserGroupRepository userGroupRepository, AnalysisCodeRepository analysisCodeRepository) {
        UserMapper.userGroupRepository = userGroupRepository;
        UserMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static UserDTO toDTO(User entity) {
        if (entity == null) return null;
        UserDTO dto = new UserDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setEncryptedPW(entity.getEncryptedPW());
        dto.setPassword(entity.getPassword());
        dto.setSalt(entity.getSalt());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setFullName(entity.getFullName());
        dto.setPosition(entity.getPosition());
        dto.setEmail1(entity.getEmail1());
        dto.setEmail2(entity.getEmail2());
        dto.setAddress1(entity.getAddress1());
        dto.setAddress2(entity.getAddress2());
        dto.setPhoneNo(entity.getPhoneNo());
        dto.setMobileNo(entity.getMobileNo());
        dto.setUseDefaultMenuItemPermissionScheme(entity.getUseDefaultMenuItemPermissionScheme());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getUserGroup() != null) {
            dto.setUserGroupObjectId(entity.getUserGroup().getObjectId());
            dto.setUserGroupId(entity.getUserGroup().getTransactionId());
        }
        if (entity.getActiveCompany() != null) {
            dto.setActiveCompanyObjectId(entity.getActiveCompany().getObjectId());
            dto.setActiveCompanyId(entity.getActiveCompany().getShortName());
        }
        if (entity.getActiveBranch() != null) {
            dto.setActiveBranchObjectId(entity.getActiveBranch().getObjectId());
            dto.setActiveBranchId(entity.getActiveBranch().getTransactionId());
        }
        return dto;
    }

    public static UserDTO toDTOWithDetails(User entity) {

        if (entity == null) return null;
        UserDTO dto = UserMapper.toDTO(entity);

        return dto;
    }

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User entity = new User();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setEncryptedPW(dto.getEncryptedPW());
        entity.setPassword(dto.getPassword());
        entity.setSalt(dto.getSalt());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setFullName(dto.getFullName());
        entity.setPosition(dto.getPosition());
        entity.setEmail1(dto.getEmail1());
        entity.setEmail2(dto.getEmail2());
        entity.setAddress1(dto.getAddress1());
        entity.setAddress2(dto.getAddress2());
        entity.setPhoneNo(dto.getPhoneNo());
        entity.setMobileNo(dto.getMobileNo());
        entity.setUseDefaultMenuItemPermissionScheme(dto.getUseDefaultMenuItemPermissionScheme());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getUserGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            UserGroup obj = userGroupRepository.findByObjectId(companyObjectId, dto.getUserGroupObjectId()).orElse(null);
            entity.setUserGroup(obj);
        }
        if (dto.getActiveCompanyObjectId() != null) {
            entity.setActiveCompany(company);
        }
        if (dto.getActiveBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getActiveBranchObjectId()).orElse(null);
            entity.setActiveBranch(obj);
        }
        return entity;
    }
}
