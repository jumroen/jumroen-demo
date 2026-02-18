package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/withholdingTaxForms")
public class WithholdingTaxFormController {

    private final WithholdingTaxFormService service;

    public WithholdingTaxFormController(WithholdingTaxFormService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WithholdingTaxFormDTO getById(@PathVariable String id) {
        System.out.println("WithholdingTaxFormController.getById id=" + id);
        return service.findByObjectId(id)
            .map(WithholdingTaxFormMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public WithholdingTaxFormDTO newEntity() {
        System.out.println("WithholdingTaxFormController.newEntity");
        WithholdingTaxForm entity = service.createNew();
        return WithholdingTaxFormMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public WithholdingTaxFormDTO create(@RequestBody WithholdingTaxFormDTO dto) {
        System.out.println("===================================");
        WithholdingTaxForm entity = WithholdingTaxFormMapper.toEntity(dto);
        System.out.println("WithholdingTaxFormController.post id=" + entity.getTransactionId());
        WithholdingTaxForm saved = service.save(entity);
        return WithholdingTaxFormMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public WithholdingTaxFormDTO update(@PathVariable String id, @RequestBody WithholdingTaxFormDTO dto) {
        WithholdingTaxForm entity = WithholdingTaxFormMapper.toEntity(dto);
        System.out.println("WithholdingTaxFormController.put id=" + id);
        WithholdingTaxForm saved = service.save(entity);
        return WithholdingTaxFormMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<WithholdingTaxFormDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(WithholdingTaxFormMapper::toDTO);
    }
}
