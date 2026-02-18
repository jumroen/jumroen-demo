package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/withholdingTaxDocuments")
public class WithholdingTaxDocumentController {

    private final WithholdingTaxDocumentService service;

    public WithholdingTaxDocumentController(WithholdingTaxDocumentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WithholdingTaxDocumentDTO getById(@PathVariable String id) {
        System.out.println("WithholdingTaxDocumentController.getById id=" + id);
        return service.findByObjectId(id)
            .map(WithholdingTaxDocumentMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public WithholdingTaxDocumentDTO newEntity() {
        System.out.println("WithholdingTaxDocumentController.newEntity");
        WithholdingTaxDocument entity = service.createNew();
        return WithholdingTaxDocumentMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public WithholdingTaxDocumentDTO create(@RequestBody WithholdingTaxDocumentDTO dto) {
        System.out.println("===================================");
        WithholdingTaxDocument entity = WithholdingTaxDocumentMapper.toEntity(dto);
        System.out.println("WithholdingTaxDocumentController.post id=" + entity.getTransactionId());
        WithholdingTaxDocument saved = service.save(entity);
        return WithholdingTaxDocumentMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public WithholdingTaxDocumentDTO update(@PathVariable String id, @RequestBody WithholdingTaxDocumentDTO dto) {
        WithholdingTaxDocument entity = WithholdingTaxDocumentMapper.toEntity(dto);
        System.out.println("WithholdingTaxDocumentController.put id=" + id);
        WithholdingTaxDocument saved = service.save(entity);
        return WithholdingTaxDocumentMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<WithholdingTaxDocumentDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(WithholdingTaxDocumentMapper::toDTO);
    }
}
