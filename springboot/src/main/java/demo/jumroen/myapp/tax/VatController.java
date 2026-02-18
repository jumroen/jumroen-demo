package demo.jumroen.myapp.tax;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/vats")
public class VatController {

    private final VatService service;

    public VatController(VatService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public VatDTO getById(@PathVariable String id) {
        System.out.println("VatController.getById id=" + id);
        return service.findByObjectId(id)
            .map(VatMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public VatDTO newEntity() {
        System.out.println("VatController.newEntity");
        Vat entity = service.createNew();
        return VatMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public VatDTO create(@RequestBody VatDTO dto) {
        System.out.println("===================================");
        Vat entity = VatMapper.toEntity(dto);
        System.out.println("VatController.post id=" + entity.getTransactionId());
        Vat saved = service.save(entity);
        return VatMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public VatDTO update(@PathVariable String id, @RequestBody VatDTO dto) {
        Vat entity = VatMapper.toEntity(dto);
        System.out.println("VatController.put id=" + id);
        Vat saved = service.save(entity);
        return VatMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<VatDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(VatMapper::toDTO);
    }
}
