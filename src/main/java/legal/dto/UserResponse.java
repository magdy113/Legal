package legal.dto;

import legal.model.AppUser;
import legal.model.Role;

public record UserResponse(Long id, String fullName, String email, Role role) {

    public static UserResponse from(AppUser u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}