package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/transactionTypes")
public class TransactionTypeController {

    private final TransactionTypeService service;

    public TransactionTypeController(TransactionTypeService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public TransactionTypeDTO getById(@PathVariable String id) {
        System.out.println("TransactionTypeController.getById id=" + id);
        return service.findByObjectId(id)
            .map(TransactionTypeMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public TransactionTypeDTO newEntity() {
        System.out.println("TransactionTypeController.newEntity");
        TransactionType entity = service.createNew();
        return TransactionTypeMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public TransactionTypeDTO create(@RequestBody TransactionTypeDTO dto) {
        System.out.println("===================================");
        TransactionType entity = TransactionTypeMapper.toEntity(dto);
        System.out.println("TransactionTypeController.post id=" + entity.getTransactionId());
        TransactionType saved = service.save(entity);
        return TransactionTypeMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public TransactionTypeDTO update(@PathVariable String id, @RequestBody TransactionTypeDTO dto) {
        TransactionType entity = TransactionTypeMapper.toEntity(dto);
        System.out.println("TransactionTypeController.put id=" + id);
        TransactionType saved = service.save(entity);
        return TransactionTypeMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<TransactionTypeDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(TransactionTypeMapper::toDTO);
    }
}
