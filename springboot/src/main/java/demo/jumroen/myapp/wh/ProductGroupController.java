package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/productGroups")
public class ProductGroupController {

    private final ProductGroupService service;

    public ProductGroupController(ProductGroupService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ProductGroupDTO getById(@PathVariable String id) {
        System.out.println("ProductGroupController.getById id=" + id);
        return service.findByObjectId(id)
            .map(ProductGroupMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public ProductGroupDTO newEntity() {
        System.out.println("ProductGroupController.newEntity");
        ProductGroup entity = service.createNew();
        return ProductGroupMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public ProductGroupDTO create(@RequestBody ProductGroupDTO dto) {
        System.out.println("===================================");
        ProductGroup entity = ProductGroupMapper.toEntity(dto);
        System.out.println("ProductGroupController.post id=" + entity.getTransactionId());
        ProductGroup saved = service.save(entity);
        return ProductGroupMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public ProductGroupDTO update(@PathVariable String id, @RequestBody ProductGroupDTO dto) {
        ProductGroup entity = ProductGroupMapper.toEntity(dto);
        System.out.println("ProductGroupController.put id=" + id);
        ProductGroup saved = service.save(entity);
        return ProductGroupMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<ProductGroupDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(ProductGroupMapper::toDTO);
    }
}
