package legal.dto;

import jakarta.validation.constraints.NotNull;
import legal.model.RequestStatus;

public record ChangeStatusRequest(@NotNull RequestStatus status) {
}