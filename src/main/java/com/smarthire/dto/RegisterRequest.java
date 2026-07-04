package com.smarthire.dto;
import com.smarthire.entity.User;
import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "Name cannot be empty") private String name;
    @NotBlank @Email(message = "Enter a valid email") private String email;
    @NotBlank @Size(min = 6, message = "Password must be at least 6 characters") private String password;
    @NotNull(message = "Role is required") private User.Role role;
    private String phone;
    private String location;
}
