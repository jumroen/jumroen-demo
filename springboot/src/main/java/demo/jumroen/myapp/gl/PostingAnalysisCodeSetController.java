package demo.jumroen.myapp.gl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/postingAnalysisCodeSets")
public class PostingAnalysisCodeSetController {

    private final PostingAnalysisCodeSetService service;

    public PostingAnalysisCodeSetController(PostingAnalysisCodeSetService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public PostingAnalysisCodeSetDTO getById(@PathVariable String id) {
        System.out.println("PostingAnalysisCodeSetController.getById id=" + id);
        return service.findByObjectId(id)
            .map(PostingAnalysisCodeSetMapper::toDTOWithDetails)
            .orElse(null);
    }

    @PostMapping
    public PostingAnalysisCodeSetDTO create(@RequestBody PostingAnalysisCodeSetDTO dto) {
        System.out.println("===================================");
        PostingAnalysisCodeSet entity = PostingAnalysisCodeSetMapper.toEntity(dto);
        System.out.println("PostingAnalysisCodeSetController.post id=" + entity.getTransactionId());
        System.out.println("analysisCodes size=" + (entity.getAnalysisCodes() != null ? entity.getAnalysisCodes().size() : 0));
        PostingAnalysisCodeSet saved = service.save(entity);
        return PostingAnalysisCodeSetMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public PostingAnalysisCodeSetDTO update(@PathVariable String id, @RequestBody PostingAnalysisCodeSetDTO dto) {
        PostingAnalysisCodeSet entity = PostingAnalysisCodeSetMapper.toEntity(dto);
        System.out.println("PostingAnalysisCodeSetController.put id=" + id);
        PostingAnalysisCodeSet saved = service.save(entity);
        return PostingAnalysisCodeSetMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<PostingAnalysisCodeSetDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(PostingAnalysisCodeSetMapper::toDTO);
    }
}
