package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/withholdingTaxs")
public class WithholdingTaxController {

    private final WithholdingTaxService service;

    public WithholdingTaxController(WithholdingTaxService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WithholdingTaxDTO getById(@PathVariable String id) {
        System.out.println("WithholdingTaxController.getById id=" + id);
        return service.findByObjectId(id)
            .map(WithholdingTaxMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public WithholdingTaxDTO newEntity() {
        System.out.println("WithholdingTaxController.newEntity");
        WithholdingTax entity = service.createNew();
        return WithholdingTaxMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public WithholdingTaxDTO create(@RequestBody WithholdingTaxDTO dto) {
        System.out.println("===================================");
        WithholdingTax entity = WithholdingTaxMapper.toEntity(dto);
        System.out.println("WithholdingTaxController.post id=" + entity.getTransactionId());
        WithholdingTax saved = service.save(entity);
        return WithholdingTaxMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public WithholdingTaxDTO update(@PathVariable String id, @RequestBody WithholdingTaxDTO dto) {
        WithholdingTax entity = WithholdingTaxMapper.toEntity(dto);
        System.out.println("WithholdingTaxController.put id=" + id);
        WithholdingTax saved = service.save(entity);
        return WithholdingTaxMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<WithholdingTaxDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(WithholdingTaxMapper::toDTO);
    }
}
