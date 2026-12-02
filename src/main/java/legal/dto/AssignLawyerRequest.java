package legal.dto;

import jakarta.validation.constraints.NotNull;

public record AssignLawyerRequest(@NotNull Long lawyerId) {
}