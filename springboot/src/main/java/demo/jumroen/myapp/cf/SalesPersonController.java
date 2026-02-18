package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/salesPersons")
public class SalesPersonController {

    private final SalesPersonService service;

    public SalesPersonController(SalesPersonService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public SalesPersonDTO getById(@PathVariable String id) {
        System.out.println("SalesPersonController.getById id=" + id);
        return service.findByObjectId(id)
            .map(SalesPersonMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public SalesPersonDTO newEntity() {
        System.out.println("SalesPersonController.newEntity");
        SalesPerson entity = service.createNew();
        return SalesPersonMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public SalesPersonDTO create(@RequestBody SalesPersonDTO dto) {
        System.out.println("===================================");
        SalesPerson entity = SalesPersonMapper.toEntity(dto);
        System.out.println("SalesPersonController.post id=" + entity.getTransactionId());
        SalesPerson saved = service.save(entity);
        return SalesPersonMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public SalesPersonDTO update(@PathVariable String id, @RequestBody SalesPersonDTO dto) {
        SalesPerson entity = SalesPersonMapper.toEntity(dto);
        System.out.println("SalesPersonController.put id=" + id);
        SalesPerson saved = service.save(entity);
        return SalesPersonMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<SalesPersonDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(SalesPersonMapper::toDTO);
    }
}
