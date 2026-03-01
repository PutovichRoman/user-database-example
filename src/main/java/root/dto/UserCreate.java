package root.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

public record UserCreate(String name, String email, String password) {

    public static final int MIN_PASSWORD_LENGTH = 8;

    @JsonIgnore
    public boolean isValidName() {
        return name != null && !name.isEmpty();
    }

    @JsonIgnore
    public boolean isValidEmail() {
        return email != null && !email.isEmpty();
    }

    @JsonIgnore
    public boolean isValidPassword() {
        return password != null && password.length() >= MIN_PASSWORD_LENGTH;
    }

    public boolean isValid() {
        return isValidName() && isValidEmail() && isValidPassword();
    }
}
