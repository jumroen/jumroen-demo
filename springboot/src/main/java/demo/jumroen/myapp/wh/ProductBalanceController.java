package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/productBalances")
public class ProductBalanceController {

    private final ProductBalanceService service;

    public ProductBalanceController(ProductBalanceService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ProductBalanceDTO getById(@PathVariable String id) {
        System.out.println("ProductBalanceController.getById id=" + id);
        return service.findByObjectId(id)
            .map(ProductBalanceMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public ProductBalanceDTO newEntity() {
        System.out.println("ProductBalanceController.newEntity");
        ProductBalance entity = service.createNew();
        return ProductBalanceMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public ProductBalanceDTO create(@RequestBody ProductBalanceDTO dto) {
        System.out.println("===================================");
        ProductBalance entity = ProductBalanceMapper.toEntity(dto);
        System.out.println("ProductBalanceController.post id=" + entity.getTransactionId());
        ProductBalance saved = service.save(entity);
        return ProductBalanceMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public ProductBalanceDTO update(@PathVariable String id, @RequestBody ProductBalanceDTO dto) {
        ProductBalance entity = ProductBalanceMapper.toEntity(dto);
        System.out.println("ProductBalanceController.put id=" + id);
        ProductBalance saved = service.save(entity);
        return ProductBalanceMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<ProductBalanceDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(ProductBalanceMapper::toDTO);
    }
}
