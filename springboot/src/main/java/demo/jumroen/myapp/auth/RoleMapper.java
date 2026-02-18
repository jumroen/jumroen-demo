package demo.jumroen.myapp.auth;

import org.springframework.stereotype.Component;

@Component
public class RoleMapper {
	
    public RoleDTO toDTO(Role role) {
        return new RoleDTO(role.getObjectId(), role.getName());
    }

    public Role toEntity(RoleDTO dto) {
        Role role = new Role();
        role.setObjectId(dto.getObjectId());
        role.setName(dto.getName());
        return role;
    }
}
