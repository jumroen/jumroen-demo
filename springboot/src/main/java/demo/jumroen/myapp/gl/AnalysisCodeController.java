package demo.jumroen.myapp.gl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/analysisCodes")
public class AnalysisCodeController {

    private final AnalysisCodeService service;

    public AnalysisCodeController(AnalysisCodeService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public AnalysisCodeDTO getById(@PathVariable String id) {
        System.out.println("AnalysisCodeController.getById id=" + id);
        return service.findByObjectId(id)
            .map(AnalysisCodeMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public AnalysisCodeDTO newEntity() {
        System.out.println("AnalysisCodeController.newEntity");
        AnalysisCode entity = service.createNew();
        return AnalysisCodeMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public AnalysisCodeDTO create(@RequestBody AnalysisCodeDTO dto) {
        System.out.println("===================================");
        AnalysisCode entity = AnalysisCodeMapper.toEntity(dto);
        System.out.println("AnalysisCodeController.post id=" + entity.getTransactionId());
        AnalysisCode saved = service.save(entity);
        return AnalysisCodeMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public AnalysisCodeDTO update(@PathVariable String id, @RequestBody AnalysisCodeDTO dto) {
        AnalysisCode entity = AnalysisCodeMapper.toEntity(dto);
        System.out.println("AnalysisCodeController.put id=" + id);
        AnalysisCode saved = service.save(entity);
        return AnalysisCodeMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<AnalysisCodeDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(AnalysisCodeMapper::toDTO);
    }
}
