package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public AccountDTO getById(@PathVariable String id) {
        System.out.println("AccountController.getById id=" + id);
        return service.findByObjectId(id)
            .map(AccountMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public AccountDTO newEntity() {
        System.out.println("AccountController.newEntity");
        Account entity = service.createNew();
        return AccountMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public AccountDTO create(@RequestBody AccountDTO dto) {
        System.out.println("===================================");
        Account entity = AccountMapper.toEntity(dto);
        System.out.println("AccountController.post id=" + entity.getTransactionId());
        System.out.println("contacts size=" + (entity.getContacts() != null ? entity.getContacts().size() : 0));
        Account saved = service.save(entity);
        return AccountMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public AccountDTO update(@PathVariable String id, @RequestBody AccountDTO dto) {
        Account entity = AccountMapper.toEntity(dto);
        System.out.println("AccountController.put id=" + id);
        Account saved = service.save(entity);
        return AccountMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<AccountDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(AccountMapper::toDTO);
    }
}
