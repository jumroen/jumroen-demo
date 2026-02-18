package demo.jumroen.myapp.gf;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/numberSeriess")
public class NumberSeriesController {

    private final NumberSeriesService service;

    public NumberSeriesController(NumberSeriesService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public NumberSeriesDTO getById(@PathVariable String id) {
        System.out.println("NumberSeriesController.getById id=" + id);
        return service.findByObjectId(id)
            .map(NumberSeriesMapper::toDTOWithDetails)
            .orElse(null);
    }

    @GetMapping("/new")
    public NumberSeriesDTO newEntity() {
        System.out.println("NumberSeriesController.newEntity");
        NumberSeries entity = service.createNew();
        return NumberSeriesMapper.toDTOWithDetails(entity);
    }

    @PostMapping
    public NumberSeriesDTO create(@RequestBody NumberSeriesDTO dto) {
        System.out.println("===================================");
        NumberSeries entity = NumberSeriesMapper.toEntity(dto);
        System.out.println("NumberSeriesController.post id=" + entity.getTransactionId());
        NumberSeries saved = service.save(entity);
        return NumberSeriesMapper.toDTOWithDetails(saved);
    }

    @PutMapping("/{id}")
    public NumberSeriesDTO update(@PathVariable String id, @RequestBody NumberSeriesDTO dto) {
        NumberSeries entity = NumberSeriesMapper.toEntity(dto);
        System.out.println("NumberSeriesController.put id=" + id);
        NumberSeries saved = service.save(entity);
        return NumberSeriesMapper.toDTOWithDetails(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<NumberSeriesDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(NumberSeriesMapper::toDTO);
    }
}
