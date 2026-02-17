package lt.webdev.currency.contoller;

import lt.webdev.currency.entity.CurrencyRate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lt.webdev.currency.service.RateService;

import java.util.List;

@RestController
@RequestMapping("/rates")
public class RateController {

    private final RateService service;

    public RateController(RateService service) {
        this.service = service;
    }

    @GetMapping
    public List<CurrencyRate> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        CurrencyRate rate = service.getById(id);

        if (rate == null) {
            return ResponseEntity.status(404).body("Not found");
        }

        return ResponseEntity.ok(rate);
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody CurrencyRate rate) {
        service.create(rate);
        return ResponseEntity.ok("Created");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }
}
