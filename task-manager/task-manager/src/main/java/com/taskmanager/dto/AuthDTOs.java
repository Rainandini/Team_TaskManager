package com.taskmanager.dto;

import com.taskmanager.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// ─── Signup ──────────────────────────────────────────────────────────────────

class SignupRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    private Role role = Role.MEMBER; // defaults to MEMBER

    public String getName()       { return name; }
    public void setName(String n) { this.name = n; }
    public String getEmail()      { return email; }
    public void setEmail(String e){ this.email = e; }
    public String getPassword()   { return password; }
    public void setPassword(String p){ this.password = p; }
    public Role getRole()         { return role; }
    public void setRole(Role r)   { this.role = r; }
}

// ─── Login ───────────────────────────────────────────────────────────────────

class LoginRequest {
    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    public String getEmail()        { return email; }
    public void setEmail(String e)  { this.email = e; }
    public String getPassword()     { return password; }
    public void setPassword(String p){ this.password = p; }
}

// ─── Auth Response ───────────────────────────────────────────────────────────

class AuthResponse {
    private String token;
    private Long userId;
    private String name;
    private String email;
    private String role;

    public AuthResponse(String token, Long userId, String name, String email, String role) {
        this.token  = token;
        this.userId = userId;
        this.name   = name;
        this.email  = email;
        this.role   = role;
    }

    public String getToken()   { return token; }
    public Long getUserId()    { return userId; }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getRole()    { return role; }
}

// ─── Role update ─────────────────────────────────────────────────────────────

class RoleUpdateRequest {
    private Role role;
    public Role getRole()       { return role; }
    public void setRole(Role r) { this.role = r; }
}
