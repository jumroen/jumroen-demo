package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/accountGroups")
public class AccountGroupController {

    private final AccountGroupService service;

    public AccountGroupController(AccountGroupService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public AccountGroupDTO getById(@PathVariable String id) {
        System.out.println("AccountGroupController.getById id=" + id);
        return service.findByObjectId(id)
            .map(AccountGroupMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public AccountGroupDTO newEntity() {
        System.out.println("AccountGroupController.newEntity");
        AccountGroup entity = service.createNew();
        return AccountGroupMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public AccountGroupDTO create(@RequestBody AccountGroupDTO dto) {
        System.out.println("===================================");
        AccountGroup entity = AccountGroupMapper.toEntity(dto);
        System.out.println("AccountGroupController.post id=" + entity.getTransactionId());
        AccountGroup saved = service.save(entity);
        return AccountGroupMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public AccountGroupDTO update(@PathVariable String id, @RequestBody AccountGroupDTO dto) {
        AccountGroup entity = AccountGroupMapper.toEntity(dto);
        System.out.println("AccountGroupController.put id=" + id);
        AccountGroup saved = service.save(entity);
        return AccountGroupMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<AccountGroupDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(AccountGroupMapper::toDTO);
    }
}
