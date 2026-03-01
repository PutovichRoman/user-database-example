package root.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.UUID;
public record User(UUID id, String name, String email, String password) implements Comparable<User> {
    @Override
    public int compareTo(User other) {
        return id.compareTo(other.id);
    }
}
