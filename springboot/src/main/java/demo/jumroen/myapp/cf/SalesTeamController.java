package demo.jumroen.myapp.cf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/salesTeams")
public class SalesTeamController {

    private final SalesTeamService service;

    public SalesTeamController(SalesTeamService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public SalesTeamDTO getById(@PathVariable String id) {
        System.out.println("SalesTeamController.getById id=" + id);
        return service.findByObjectId(id)
            .map(SalesTeamMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public SalesTeamDTO newEntity() {
        System.out.println("SalesTeamController.newEntity");
        SalesTeam entity = service.createNew();
        return SalesTeamMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public SalesTeamDTO create(@RequestBody SalesTeamDTO dto) {
        System.out.println("===================================");
        SalesTeam entity = SalesTeamMapper.toEntity(dto);
        System.out.println("SalesTeamController.post id=" + entity.getTransactionId());
        System.out.println("salesPersons size=" + (entity.getSalesPersons() != null ? entity.getSalesPersons().size() : 0));
        SalesTeam saved = service.save(entity);
        return SalesTeamMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public SalesTeamDTO update(@PathVariable String id, @RequestBody SalesTeamDTO dto) {
        SalesTeam entity = SalesTeamMapper.toEntity(dto);
        System.out.println("SalesTeamController.put id=" + id);
        SalesTeam saved = service.save(entity);
        return SalesTeamMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<SalesTeamDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(SalesTeamMapper::toDTO);
    }
}
