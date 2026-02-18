package demo.jumroen.myapp.wh;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService service;

    public WarehouseController(WarehouseService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WarehouseDTO getById(@PathVariable String id) {
        System.out.println("WarehouseController.getById id=" + id);
        return service.findByObjectId(id)
            .map(WarehouseMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public WarehouseDTO newEntity() {
        System.out.println("WarehouseController.newEntity");
        Warehouse entity = service.createNew();
        return WarehouseMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public WarehouseDTO create(@RequestBody WarehouseDTO dto) {
        System.out.println("===================================");
        Warehouse entity = WarehouseMapper.toEntity(dto);
        System.out.println("WarehouseController.post id=" + entity.getTransactionId());
        Warehouse saved = service.save(entity);
        return WarehouseMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public WarehouseDTO update(@PathVariable String id, @RequestBody WarehouseDTO dto) {
        Warehouse entity = WarehouseMapper.toEntity(dto);
        System.out.println("WarehouseController.put id=" + id);
        Warehouse saved = service.save(entity);
        return WarehouseMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<WarehouseDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(WarehouseMapper::toDTO);
    }
}
