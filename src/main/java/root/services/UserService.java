package root.services;

import org.springframework.stereotype.Service;
import root.dto.UserCreate;
import root.dto.UserResponse;
import root.entity.User;
import root.errors.EmailAlreadyExistsException;

import java.util.*;

@Service
public class UserService {
    private final Map<UUID, User> usersMap = new HashMap<>(150);

    public UserResponse create(UserCreate createInfo) throws IllegalArgumentException, EmailAlreadyExistsException {
        if (!createInfo.isValid()) {
            throw new IllegalArgumentException("Invalid user creation");
        }
        if (usersMap.values().stream()
                .anyMatch(user -> user.email().equals(createInfo.email()))) {
            throw new EmailAlreadyExistsException();
        }
        User user = new User(UUID.randomUUID(), createInfo.name(), createInfo.email(), createInfo.password());
        usersMap.put(user.id(), user);
        return new UserResponse(user);
    }

    public List<UserResponse> getUsersByName(String name) throws IllegalArgumentException, NoSuchElementException {
        if (name == null) {
            throw new IllegalArgumentException("Name must not be null");
        }
        List<UserResponse> matchingUsers = usersMap.values().stream()
                .filter(user -> Objects.equals(user.name(), name))
                .map(user -> new UserResponse(user.id(), user.name(), user.email()))
                .toList();
        if (matchingUsers.isEmpty()) {
            throw new NoSuchElementException("No user found with name " + name);
        }
        return matchingUsers;
    }

    public List<UserResponse> getAllUsers() {
        return usersMap.values().stream()
                .map(user -> new UserResponse(user.id(), user.name(), user.email()))
                .toList();
    }
}
