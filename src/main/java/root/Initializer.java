package root;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import root.dto.UserCreate;
import root.dto.UserResponse;
import root.services.UserService;

import java.util.List;

@Component
public class Initializer implements CommandLineRunner {
    private final UserService userService;
    private final Logger log = LoggerFactory.getLogger(Initializer.class);

    @Autowired
    public Initializer(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) {
        List<UserResponse> responses = List.of(
                userService.create(new UserCreate("Roma", "first_email0@mail.com", "i1like2vodka3")),
                userService.create(new UserCreate("Polina", "second_email0@mail.com", "live1good2"))
        );
        log.info("Created new users: {}", responses);
    }
}
