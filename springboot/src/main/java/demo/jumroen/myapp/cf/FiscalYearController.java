package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/fiscalYears")
public class FiscalYearController {

    private final FiscalYearService service;

    public FiscalYearController(FiscalYearService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public FiscalYearDTO getById(@PathVariable String id) {
        System.out.println("FiscalYearController.getById id=" + id);
        return service.findByObjectId(id)
            .map(FiscalYearMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public FiscalYearDTO newEntity() {
        System.out.println("FiscalYearController.newEntity");
        FiscalYear entity = service.createNew();
        return FiscalYearMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public FiscalYearDTO create(@RequestBody FiscalYearDTO dto) {
        System.out.println("===================================");
        FiscalYear entity = FiscalYearMapper.toEntity(dto);
        System.out.println("FiscalYearController.post id=" + entity.getTransactionId());
        System.out.println("fiscalPeriods size=" + (entity.getFiscalPeriods() != null ? entity.getFiscalPeriods().size() : 0));
        FiscalYear saved = service.save(entity);
        return FiscalYearMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public FiscalYearDTO update(@PathVariable String id, @RequestBody FiscalYearDTO dto) {
        FiscalYear entity = FiscalYearMapper.toEntity(dto);
        System.out.println("FiscalYearController.put id=" + id);
        FiscalYear saved = service.save(entity);
        return FiscalYearMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<FiscalYearDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(FiscalYearMapper::toDTO);
    }
}
