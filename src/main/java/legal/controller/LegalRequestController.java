package legal.controller;

import jakarta.validation.Valid;
import legal.dto.AssignLawyerRequest;
import legal.dto.ChangeStatusRequest;
import legal.dto.CreateLegalRequest;
import legal.dto.LegalRequestResponse;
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
    public LegalRequestResponse create(@Valid @RequestBody CreateLegalRequest dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<LegalRequestResponse> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LegalRequestResponse get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}/assign")
    public LegalRequestResponse assign(@PathVariable Long id, @Valid @RequestBody AssignLawyerRequest dto) {
        return service.assign(id, dto.lawyerId());
    }

    @PutMapping("/{id}/status")
    public LegalRequestResponse changeStatus(@PathVariable Long id, @Valid @RequestBody ChangeStatusRequest dto) {
        return service.changeStatus(id, dto.status());
    }
}