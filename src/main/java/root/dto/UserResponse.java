package root.dto;

import root.entity.User;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String email) {
    public UserResponse(User user) {
        this(user.id(), user.name(), user.email());
    }
}
