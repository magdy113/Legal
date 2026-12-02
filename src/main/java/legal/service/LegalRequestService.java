package legal.service;

import legal.dto.CreateLegalRequest;
import legal.model.LegalRequest;
import legal.repository.LegalRequestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LegalRequestService {

    private final LegalRequestRepository repository;

    public LegalRequestService(LegalRequestRepository repository) {
        this.repository = repository;
    }

    public LegalRequest create(CreateLegalRequest dto) {
        LegalRequest request = new LegalRequest();
        request.setTitle(dto.title());
        request.setDescription(dto.description());
        return repository.save(request);
    }

    public List<LegalRequest> findAll() {
        return repository.findAll();
    }

    public LegalRequest findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Legal request not found"));
    }
}