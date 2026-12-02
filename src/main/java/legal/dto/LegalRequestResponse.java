package legal.dto;

import legal.model.LegalRequest;
import legal.model.RequestStatus;

import java.time.Instant;

public record LegalRequestResponse(
        Long id,
        String title,
        String description,
        RequestStatus status,
        Instant createdAt,
        UserResponse requester,
        UserResponse assignedLawyer) {

    public static LegalRequestResponse from(LegalRequest r) {
        return new LegalRequestResponse(
                r.getId(), r.getTitle(), r.getDescription(), r.getStatus(), r.getCreatedAt(),
                UserResponse.from(r.getRequester()),
                r.getAssignedLawyer() == null ? null : UserResponse.from(r.getAssignedLawyer()));
    }
}