package legal.controller;

import jakarta.validation.Valid;
import legal.dto.CreateLegalRequest;
import legal.model.LegalRequest;
import legal.service.LegalRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class LegalRequestController {

    private final LegalRequestService service;

    public LegalRequestController(LegalRequestService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LegalRequest create(@Valid @RequestBody CreateLegalRequest dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<LegalRequest> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LegalRequest get(@PathVariable Long id) {
        return service.findById(id);
    }
}