package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/contactPersons")
public class ContactPersonController {

    private final ContactPersonService service;

    public ContactPersonController(ContactPersonService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ContactPersonDTO getById(@PathVariable String id) {
        System.out.println("ContactPersonController.getById id=" + id);
        return service.findByObjectId(id)
            .map(ContactPersonMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public ContactPersonDTO newEntity() {
        System.out.println("ContactPersonController.newEntity");
        ContactPerson entity = service.createNew();
        return ContactPersonMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public ContactPersonDTO create(@RequestBody ContactPersonDTO dto) {
        System.out.println("===================================");
        ContactPerson entity = ContactPersonMapper.toEntity(dto);
        System.out.println("ContactPersonController.post id=" + entity.getTransactionId());
        ContactPerson saved = service.save(entity);
        return ContactPersonMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public ContactPersonDTO update(@PathVariable String id, @RequestBody ContactPersonDTO dto) {
        ContactPerson entity = ContactPersonMapper.toEntity(dto);
        System.out.println("ContactPersonController.put id=" + id);
        ContactPerson saved = service.save(entity);
        return ContactPersonMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<ContactPersonDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(ContactPersonMapper::toDTO);
    }
}
