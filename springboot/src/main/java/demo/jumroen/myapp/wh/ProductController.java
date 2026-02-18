package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable String id) {
        System.out.println("ProductController.getById id=" + id);
        return service.findByObjectId(id)
            .map(ProductMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public ProductDTO newEntity() {
        System.out.println("ProductController.newEntity");
        Product entity = service.createNew();
        return ProductMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public ProductDTO create(@RequestBody ProductDTO dto) {
        System.out.println("===================================");
        Product entity = ProductMapper.toEntity(dto);
        System.out.println("ProductController.post id=" + entity.getTransactionId());
        Product saved = service.save(entity);
        return ProductMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable String id, @RequestBody ProductDTO dto) {
        Product entity = ProductMapper.toEntity(dto);
        System.out.println("ProductController.put id=" + id);
        Product saved = service.save(entity);
        return ProductMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<ProductDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(ProductMapper::toDTO);
    }
}
