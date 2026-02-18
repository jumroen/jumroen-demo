package demo.jumroen.myapp.auth;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	private final RoleService roleService;
    
    public RoleController(RoleService roleService) {
		super();
		this.roleService = roleService;
	}

    @PostMapping("/enquiry")
    public Page<RoleDTO> enquiryRoles(
    		@RequestParam(defaultValue = "0") int page,
              @RequestParam(defaultValue = "10") int size,
              @RequestBody(required = false) RoleDTO filters) {
    return roleService.enquiry(page, size, filters);
    }
    
    @GetMapping("/{objectId}")
    public RoleDTO getById(@PathVariable String objectId) {
        return roleService.getById(objectId);
    }

    @GetMapping("/new")
    public RoleDTO newRole() {
        return roleService.newRole();
    }

    @PostMapping
    public RoleDTO save(@RequestBody RoleDTO dto) {
        return roleService.save(dto);
    }

    @DeleteMapping("/{objectId}")
    public void delete(@PathVariable String objectId) {
        roleService.delete(objectId);
    }
}
