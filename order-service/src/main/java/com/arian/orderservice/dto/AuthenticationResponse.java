package com.arian.orderservice.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthenticationResponse {

    private String accessToken;

    private String refreshToken;
}