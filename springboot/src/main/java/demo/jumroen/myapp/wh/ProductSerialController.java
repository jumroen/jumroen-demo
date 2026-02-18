package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/productSerials")
public class ProductSerialController {

    private final ProductSerialService service;

    public ProductSerialController(ProductSerialService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ProductSerialDTO getById(@PathVariable String id) {
        System.out.println("ProductSerialController.getById id=" + id);
        return service.findByObjectId(id)
            .map(ProductSerialMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public ProductSerialDTO newEntity() {
        System.out.println("ProductSerialController.newEntity");
        ProductSerial entity = service.createNew();
        return ProductSerialMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public ProductSerialDTO create(@RequestBody ProductSerialDTO dto) {
        System.out.println("===================================");
        ProductSerial entity = ProductSerialMapper.toEntity(dto);
        System.out.println("ProductSerialController.post id=" + entity.getTransactionId());
        ProductSerial saved = service.save(entity);
        return ProductSerialMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public ProductSerialDTO update(@PathVariable String id, @RequestBody ProductSerialDTO dto) {
        ProductSerial entity = ProductSerialMapper.toEntity(dto);
        System.out.println("ProductSerialController.put id=" + id);
        ProductSerial saved = service.save(entity);
        return ProductSerialMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<ProductSerialDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(ProductSerialMapper::toDTO);
    }
}
