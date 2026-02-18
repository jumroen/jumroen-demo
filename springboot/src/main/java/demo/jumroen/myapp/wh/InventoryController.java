package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/inventorys")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public InventoryDTO getById(@PathVariable String id) {
        System.out.println("InventoryController.getById id=" + id);
        return service.findByObjectId(id)
            .map(InventoryMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public InventoryDTO newEntity() {
        System.out.println("InventoryController.newEntity");
        Inventory entity = service.createNew();
        return InventoryMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public InventoryDTO create(@RequestBody InventoryDTO dto) {
        System.out.println("===================================");
        Inventory entity = InventoryMapper.toEntity(dto);
        System.out.println("InventoryController.post id=" + entity.getTransactionId());
        System.out.println("productSerials size=" + (entity.getProductSerials() != null ? entity.getProductSerials().size() : 0));
        Inventory saved = service.save(entity);
        return InventoryMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public InventoryDTO update(@PathVariable String id, @RequestBody InventoryDTO dto) {
        Inventory entity = InventoryMapper.toEntity(dto);
        System.out.println("InventoryController.put id=" + id);
        Inventory saved = service.save(entity);
        return InventoryMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<InventoryDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(InventoryMapper::toDTO);
    }
}
