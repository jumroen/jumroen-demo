package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/transactionSources")
public class TransactionSourceController {

    private final TransactionSourceService service;

    public TransactionSourceController(TransactionSourceService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public TransactionSourceDTO getById(@PathVariable String id) {
        System.out.println("TransactionSourceController.getById id=" + id);
        return service.findByObjectId(id)
            .map(TransactionSourceMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public TransactionSourceDTO newEntity() {
        System.out.println("TransactionSourceController.newEntity");
        TransactionSource entity = service.createNew();
        return TransactionSourceMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public TransactionSourceDTO create(@RequestBody TransactionSourceDTO dto) {
        System.out.println("===================================");
        TransactionSource entity = TransactionSourceMapper.toEntity(dto);
        System.out.println("TransactionSourceController.post id=" + entity.getTransactionId());
        TransactionSource saved = service.save(entity);
        return TransactionSourceMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public TransactionSourceDTO update(@PathVariable String id, @RequestBody TransactionSourceDTO dto) {
        TransactionSource entity = TransactionSourceMapper.toEntity(dto);
        System.out.println("TransactionSourceController.put id=" + id);
        TransactionSource saved = service.save(entity);
        return TransactionSourceMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<TransactionSourceDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(TransactionSourceMapper::toDTO);
    }
}
