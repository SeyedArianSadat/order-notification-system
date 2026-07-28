package com.arian.orderservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Login Response")
public class LoginResponse {

    @Schema(description = "JWT Access Token")
    private String accessToken;

    @Schema(description = "refresh token")
    private String refreshToken;

    @Schema(example = "Bearer")
    private String type;

    @Schema(example = "Arian")
    private String username;

    @Schema(example = "arian@gmail.com")
    private String email;

    @Schema(example = "USER")
    private String role;
}