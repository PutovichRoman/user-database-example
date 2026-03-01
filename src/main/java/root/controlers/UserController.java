package root.controlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import root.dto.UserCreate;
import root.dto.UserResponse;
import root.services.UserService;

import java.util.List;

@RestController
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/{name}")
    public ResponseEntity<List<UserResponse>> getUsersByName(@PathVariable("name") String name) throws RuntimeException {
        return ResponseEntity.ok(userService.getUsersByName(name));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserCreate createInfo) throws IllegalArgumentException {
        return ResponseEntity.status(HttpStatus.CREATED).
                body(userService.create(createInfo));
    }
}
