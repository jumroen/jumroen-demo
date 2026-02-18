package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/withholdingTaxSlips")
public class WithholdingTaxSlipController {

    private final WithholdingTaxSlipService service;

    public WithholdingTaxSlipController(WithholdingTaxSlipService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WithholdingTaxSlipDTO getById(@PathVariable String id) {
        System.out.println("WithholdingTaxSlipController.getById id=" + id);
        return service.findByObjectId(id)
            .map(WithholdingTaxSlipMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public WithholdingTaxSlipDTO newEntity() {
        System.out.println("WithholdingTaxSlipController.newEntity");
        WithholdingTaxSlip entity = service.createNew();
        return WithholdingTaxSlipMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public WithholdingTaxSlipDTO create(@RequestBody WithholdingTaxSlipDTO dto) {
        System.out.println("===================================");
        WithholdingTaxSlip entity = WithholdingTaxSlipMapper.toEntity(dto);
        System.out.println("WithholdingTaxSlipController.post id=" + entity.getTransactionId());
        WithholdingTaxSlip saved = service.save(entity);
        return WithholdingTaxSlipMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public WithholdingTaxSlipDTO update(@PathVariable String id, @RequestBody WithholdingTaxSlipDTO dto) {
        WithholdingTaxSlip entity = WithholdingTaxSlipMapper.toEntity(dto);
        System.out.println("WithholdingTaxSlipController.put id=" + id);
        WithholdingTaxSlip saved = service.save(entity);
        return WithholdingTaxSlipMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<WithholdingTaxSlipDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(WithholdingTaxSlipMapper::toDTO);
    }
}
