package demo.jumroen.myapp.auth;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class RoleService {

	private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public RoleService(RoleRepository roleRepository, RoleMapper roleMapper) {
		super();
		this.roleRepository = roleRepository;
		this.roleMapper = roleMapper;
	}

    // 🔎 Enquiry	
    public Page<RoleDTO> enquiry(int page, int size, RoleDTO filters) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Role> result;
        if (filters != null && filters.getName() != null && !filters.getName().isEmpty()) {
            result = roleRepository.findByNameContainingIgnoreCase(filters.getName(), pageable);
        } else {
            result = roleRepository.findAll(pageable);
        }

        return result.map(roleMapper::toDTO);
    }
    
    public RoleDTO getById(String objectId) {
        Role role = roleRepository.findById(objectId)
                .orElseThrow(() -> new RuntimeException("Role not found: " + objectId));
        return roleMapper.toDTO(role);
    }

    @Transactional
    public RoleDTO save(RoleDTO dto) {
        Role role;

        System.out.println("Saving Role pass1: dto=" + dto.getObjectId() + " - " + dto.getName());
        
        if (dto.getObjectId() == null || dto.getObjectId().isEmpty()) {
            // 🆕 New role
            role = new Role();
            //role.setObjectId(UUID.randomUUID().toString().replace("-", ""));
            role.setName(dto.getName());
        	System.out.println("Saving Role pass2: new role=" + role.getObjectId() + " - " + role.getName());
        	
        } else {
            // ✏️ Update existing
            role = roleRepository.findById(dto.getObjectId())
                    .orElseThrow(() -> new RuntimeException("Role not found"));            
            role.setName(dto.getName());
            System.out.println("Saving Role pass3: update role=" + role.getObjectId() + " - " + role.getName());
        }

        Role saved = roleRepository.save(role);
        System.out.println("Saving Role pass4: saved=" + saved.getObjectId() + " - " + saved.getName());
        
        return roleMapper.toDTO(saved);
    }
    
    @Transactional
    public void delete(String objectId) {
        roleRepository.deleteById(objectId);
    }

    public RoleDTO newRole() {
        RoleDTO dto = new RoleDTO();
        dto.setName("");
        return dto;
    }
}
