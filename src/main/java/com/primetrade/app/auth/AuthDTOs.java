package com.primetrade.app.auth;

import com.primetrade.app.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

class RegisterRequest {
    @NotBlank(message = "Name is required")
    public String name;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    public String email;
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    public String password;
    public Role role = Role.USER;
}

class LoginRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    public String email;
    @NotBlank(message = "Password is required")
    public String password;
}

class AuthResponse {
    private String token;
    private String email;
    private String name;
    private String role;
    private String message;

    public AuthResponse() {}
    public AuthResponse(String token, String email, String name, String role, String message) {
        this.token = token; this.email = email; this.name = name;
        this.role = role; this.message = message;
    }

    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getMessage() { return message; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String token, email, name, role, message;
        public Builder token(String t) { this.token = t; return this; }
        public Builder email(String e) { this.email = e; return this; }
        public Builder name(String n) { this.name = n; return this; }
        public Builder role(String r) { this.role = r; return this; }
        public Builder message(String m) { this.message = m; return this; }
        public AuthResponse build() { return new AuthResponse(token, email, name, role, message); }
    }
}