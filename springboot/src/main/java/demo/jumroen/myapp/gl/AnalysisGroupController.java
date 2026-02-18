package demo.jumroen.myapp.gl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/analysisGroups")
public class AnalysisGroupController {

    private final AnalysisGroupService service;

    public AnalysisGroupController(AnalysisGroupService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public AnalysisGroupDTO getById(@PathVariable String id) {
        System.out.println("AnalysisGroupController.getById id=" + id);
        return service.findByObjectId(id)
            .map(AnalysisGroupMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public AnalysisGroupDTO newEntity() {
        System.out.println("AnalysisGroupController.newEntity");
        AnalysisGroup entity = service.createNew();
        return AnalysisGroupMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public AnalysisGroupDTO create(@RequestBody AnalysisGroupDTO dto) {
        System.out.println("===================================");
        AnalysisGroup entity = AnalysisGroupMapper.toEntity(dto);
        System.out.println("AnalysisGroupController.post id=" + entity.getTransactionId());
        System.out.println("analysisCodes size=" + (entity.getAnalysisCodes() != null ? entity.getAnalysisCodes().size() : 0));
        AnalysisGroup saved = service.save(entity);
        return AnalysisGroupMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public AnalysisGroupDTO update(@PathVariable String id, @RequestBody AnalysisGroupDTO dto) {
        AnalysisGroup entity = AnalysisGroupMapper.toEntity(dto);
        System.out.println("AnalysisGroupController.put id=" + id);
        AnalysisGroup saved = service.save(entity);
        return AnalysisGroupMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<AnalysisGroupDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(AnalysisGroupMapper::toDTO);
    }
}
