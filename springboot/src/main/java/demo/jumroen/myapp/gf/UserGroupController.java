package demo.jumroen.myapp.gf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/userGroups")
public class UserGroupController {

    private final UserGroupService service;

    public UserGroupController(UserGroupService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public UserGroupDTO getById(@PathVariable String id) {
        System.out.println("UserGroupController.getById id=" + id);
        return service.findByObjectId(id)
            .map(UserGroupMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public UserGroupDTO newEntity() {
        System.out.println("UserGroupController.newEntity");
        UserGroup entity = service.createNew();
        return UserGroupMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public UserGroupDTO create(@RequestBody UserGroupDTO dto) {
        System.out.println("===================================");
        UserGroup entity = UserGroupMapper.toEntity(dto);
        System.out.println("UserGroupController.post id=" + entity.getTransactionId());
        UserGroup saved = service.save(entity);
        return UserGroupMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public UserGroupDTO update(@PathVariable String id, @RequestBody UserGroupDTO dto) {
        UserGroup entity = UserGroupMapper.toEntity(dto);
        System.out.println("UserGroupController.put id=" + id);
        UserGroup saved = service.save(entity);
        return UserGroupMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<UserGroupDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(UserGroupMapper::toDTO);
    }
}
