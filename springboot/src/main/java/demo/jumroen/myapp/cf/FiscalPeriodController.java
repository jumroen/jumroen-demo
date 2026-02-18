package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/fiscalPeriods")
public class FiscalPeriodController {

    private final FiscalPeriodService service;

    public FiscalPeriodController(FiscalPeriodService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public FiscalPeriodDTO getById(@PathVariable String id) {
        System.out.println("FiscalPeriodController.getById id=" + id);
        return service.findByObjectId(id)
            .map(FiscalPeriodMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public FiscalPeriodDTO newEntity() {
        System.out.println("FiscalPeriodController.newEntity");
        FiscalPeriod entity = service.createNew();
        return FiscalPeriodMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public FiscalPeriodDTO create(@RequestBody FiscalPeriodDTO dto) {
        System.out.println("===================================");
        FiscalPeriod entity = FiscalPeriodMapper.toEntity(dto);
        System.out.println("FiscalPeriodController.post id=" + entity.getTransactionId());
        FiscalPeriod saved = service.save(entity);
        return FiscalPeriodMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public FiscalPeriodDTO update(@PathVariable String id, @RequestBody FiscalPeriodDTO dto) {
        FiscalPeriod entity = FiscalPeriodMapper.toEntity(dto);
        System.out.println("FiscalPeriodController.put id=" + id);
        FiscalPeriod saved = service.save(entity);
        return FiscalPeriodMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<FiscalPeriodDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(FiscalPeriodMapper::toDTO);
    }
}
