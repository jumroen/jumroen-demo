package demo.jumroen.myapp.om;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/salesIssueDetails")
public class SalesIssueDetailController {

    private final SalesIssueDetailService service;

    public SalesIssueDetailController(SalesIssueDetailService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public SalesIssueDetailDTO getById(@PathVariable String id) {
        System.out.println("SalesIssueDetailController.getById id=" + id);
        return service.findByObjectId(id)
            .map(SalesIssueDetailMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public SalesIssueDetailDTO newEntity() {
        System.out.println("SalesIssueDetailController.newEntity");
        SalesIssueDetail entity = service.createNew();
        return SalesIssueDetailMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public SalesIssueDetailDTO create(@RequestBody SalesIssueDetailDTO dto) {
        System.out.println("===================================");
        SalesIssueDetail entity = SalesIssueDetailMapper.toEntity(dto);
        System.out.println("SalesIssueDetailController.post id=" + entity.getTransactionId());
        SalesIssueDetail saved = service.save(entity);
        return SalesIssueDetailMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public SalesIssueDetailDTO update(@PathVariable String id, @RequestBody SalesIssueDetailDTO dto) {
        SalesIssueDetail entity = SalesIssueDetailMapper.toEntity(dto);
        System.out.println("SalesIssueDetailController.put id=" + id);
        SalesIssueDetail saved = service.save(entity);
        return SalesIssueDetailMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<SalesIssueDetailDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(SalesIssueDetailMapper::toDTO);
    }
}
