package legal.service;

import legal.dto.CreateLegalRequest;
import legal.dto.LegalRequestResponse;
import legal.model.AppUser;
import legal.model.LegalRequest;
import legal.model.RequestStatus;
import legal.model.Role;
import legal.repository.AppUserRepository;
import legal.repository.LegalRequestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static legal.model.RequestStatus.*;

@Service
public class LegalRequestService {

    // The only status changes allowed through the status endpoint.
    // ASSIGNED is reached only through the assign endpoint.
    private static final Map<RequestStatus, Set<RequestStatus>> ALLOWED = Map.of(
            SUBMITTED, Set.of(IN_REVIEW, CLOSED),
            IN_REVIEW, Set.of(CLOSED),
            ASSIGNED, Set.of(ANSWERED, CLOSED),
            ANSWERED, Set.of(CLOSED),
            CLOSED, Set.of());

    private final LegalRequestRepository requests;
    private final AppUserRepository users;

    public LegalRequestService(LegalRequestRepository requests, AppUserRepository users) {
        this.requests = requests;
        this.users = users;
    }

    @Transactional
    public LegalRequestResponse create(CreateLegalRequest dto) {
        AppUser requester = findUser(dto.requesterId());
        if (requester.getRole() != Role.EMPLOYEE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only employees can submit requests");
        }
        LegalRequest request = new LegalRequest();
        request.setTitle(dto.title());
        request.setDescription(dto.description());
        request.setRequester(requester);
        return LegalRequestResponse.from(requests.save(request));
    }

    @Transactional(readOnly = true)
    public List<LegalRequestResponse> findAll() {
        return requests.findAll().stream().map(LegalRequestResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public LegalRequestResponse findById(Long id) {
        return LegalRequestResponse.from(findRequest(id));
    }

    @Transactional
    public LegalRequestResponse assign(Long id, Long lawyerId) {
        LegalRequest request = findRequest(id);
        AppUser lawyer = findUser(lawyerId);
        if (lawyer.getRole() != Role.LAWYER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User is not a lawyer");
        }
        if (request.getStatus() != SUBMITTED && request.getStatus() != IN_REVIEW) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A request in status " + request.getStatus() + " cannot be assigned");
        }
        request.setAssignedLawyer(lawyer);
        request.setStatus(ASSIGNED);
        return LegalRequestResponse.from(request);
    }

    @Transactional
    public LegalRequestResponse changeStatus(Long id, RequestStatus newStatus) {
        LegalRequest request = findRequest(id);
        if (!ALLOWED.get(request.getStatus()).contains(newStatus)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cannot change status from " + request.getStatus() + " to " + newStatus);
        }
        request.setStatus(newStatus);
        return LegalRequestResponse.from(request);
    }

    private LegalRequest findRequest(Long id) {
        return requests.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Legal request not found"));
    }

    private AppUser findUser(Long id) {
        return users.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id));
    }
}