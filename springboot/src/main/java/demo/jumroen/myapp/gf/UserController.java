package demo.jumroen.myapp.gf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable String id) {
        System.out.println("UserController.getById id=" + id);
        return service.findByObjectId(id)
            .map(UserMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public UserDTO newEntity() {
        System.out.println("UserController.newEntity");
        User entity = service.createNew();
        return UserMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public UserDTO create(@RequestBody UserDTO dto) {
        System.out.println("===================================");
        User entity = UserMapper.toEntity(dto);
        System.out.println("UserController.post id=" + entity.getTransactionId());
        User saved = service.save(entity);
        return UserMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public UserDTO update(@PathVariable String id, @RequestBody UserDTO dto) {
        User entity = UserMapper.toEntity(dto);
        System.out.println("UserController.put id=" + id);
        User saved = service.save(entity);
        return UserMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<UserDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(UserMapper::toDTO);
    }
}
