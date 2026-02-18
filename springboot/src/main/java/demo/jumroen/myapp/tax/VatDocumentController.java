package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/vatDocuments")
public class VatDocumentController {

    private final VatDocumentService service;

    public VatDocumentController(VatDocumentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public VatDocumentDTO getById(@PathVariable String id) {
        System.out.println("VatDocumentController.getById id=" + id);
        return service.findByObjectId(id)
            .map(VatDocumentMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public VatDocumentDTO newEntity() {
        System.out.println("VatDocumentController.newEntity");
        VatDocument entity = service.createNew();
        return VatDocumentMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public VatDocumentDTO create(@RequestBody VatDocumentDTO dto) {
        System.out.println("===================================");
        VatDocument entity = VatDocumentMapper.toEntity(dto);
        System.out.println("VatDocumentController.post id=" + entity.getTransactionId());
        VatDocument saved = service.save(entity);
        return VatDocumentMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public VatDocumentDTO update(@PathVariable String id, @RequestBody VatDocumentDTO dto) {
        VatDocument entity = VatDocumentMapper.toEntity(dto);
        System.out.println("VatDocumentController.put id=" + id);
        VatDocument saved = service.save(entity);
        return VatDocumentMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<VatDocumentDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(VatDocumentMapper::toDTO);
    }
}
