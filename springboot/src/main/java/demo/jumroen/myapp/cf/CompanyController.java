package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/companys")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public CompanyDTO getById(@PathVariable String id) {
        System.out.println("CompanyController.getById id=" + id);
        return service.findByObjectId(id)
            .map(CompanyMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public CompanyDTO newEntity() {
        System.out.println("CompanyController.newEntity");
        Company entity = service.createNew();
        return CompanyMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public CompanyDTO create(@RequestBody CompanyDTO dto) {
        System.out.println("===================================");
        Company entity = CompanyMapper.toEntity(dto);
        System.out.println("CompanyController.post id=" + entity.getTransactionId());
        System.out.println("propertyValues size=" + (entity.getPropertyValues() != null ? entity.getPropertyValues().size() : 0));
        Company saved = service.save(entity);
        return CompanyMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public CompanyDTO update(@PathVariable String id, @RequestBody CompanyDTO dto) {
        Company entity = CompanyMapper.toEntity(dto);
        System.out.println("CompanyController.put id=" + id);
        Company saved = service.save(entity);
        return CompanyMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<CompanyDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(CompanyMapper::toDTO);
    }
}
