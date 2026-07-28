package com.arian.orderservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Login Request")
public class LoginRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    @Schema(example = "arian@gmail.com")
    private String email;

    @NotBlank(message = "Password is required")
    @Schema(example = "12345678")
    private String password;
}