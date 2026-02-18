package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/bankBooks")
public class BankBookController {

    private final BankBookService service;

    public BankBookController(BankBookService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public BankBookDTO getById(@PathVariable String id) {
        System.out.println("BankBookController.getById id=" + id);
        return service.findByObjectId(id)
            .map(BankBookMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public BankBookDTO newEntity() {
        System.out.println("BankBookController.newEntity");
        BankBook entity = service.createNew();
        return BankBookMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public BankBookDTO create(@RequestBody BankBookDTO dto) {
        System.out.println("===================================");
        BankBook entity = BankBookMapper.toEntity(dto);
        System.out.println("BankBookController.post id=" + entity.getTransactionId());
        BankBook saved = service.save(entity);
        return BankBookMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public BankBookDTO update(@PathVariable String id, @RequestBody BankBookDTO dto) {
        BankBook entity = BankBookMapper.toEntity(dto);
        System.out.println("BankBookController.put id=" + id);
        BankBook saved = service.save(entity);
        return BankBookMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<BankBookDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(BankBookMapper::toDTO);
    }

    @GetMapping("/lookup")
    public Page<BankBookDTO> lookup(
        @RequestParam(required = false) String keyword,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.lookup(keyword, PageRequest.of(page, size))
            .map(BankBookMapper::toDTO);
    }
}
