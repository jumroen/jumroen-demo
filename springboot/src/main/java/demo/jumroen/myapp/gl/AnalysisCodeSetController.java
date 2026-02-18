package demo.jumroen.myapp.gl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/analysisCodeSets")
public class AnalysisCodeSetController {

    private final AnalysisCodeSetService service;

    public AnalysisCodeSetController(AnalysisCodeSetService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public AnalysisCodeSetDTO getById(@PathVariable String id) {
        System.out.println("AnalysisCodeSetController.getById id=" + id);
        return service.findByObjectId(id)
            .map(AnalysisCodeSetMapper::toDTOWithDetails)
            .orElse(null);
    }

    @PostMapping
    public AnalysisCodeSetDTO create(@RequestBody AnalysisCodeSetDTO dto) {
        System.out.println("===================================");
        AnalysisCodeSet entity = AnalysisCodeSetMapper.toEntity(dto);
        System.out.println("AnalysisCodeSetController.post id=" + entity.getTransactionId());
        System.out.println("analysisCodes size=" + (entity.getAnalysisCodes() != null ? entity.getAnalysisCodes().size() : 0));
        AnalysisCodeSet saved = service.save(entity);
        return AnalysisCodeSetMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public AnalysisCodeSetDTO update(@PathVariable String id, @RequestBody AnalysisCodeSetDTO dto) {
        AnalysisCodeSet entity = AnalysisCodeSetMapper.toEntity(dto);
        System.out.println("AnalysisCodeSetController.put id=" + id);
        AnalysisCodeSet saved = service.save(entity);
        return AnalysisCodeSetMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<AnalysisCodeSetDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(AnalysisCodeSetMapper::toDTO);
    }
}
