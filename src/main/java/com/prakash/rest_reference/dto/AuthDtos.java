package com.prakash.rest_reference.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthDtos {

    private AuthDtos() {
    }

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {
    }

    public record TokenResponse(
            String accessToken,
            String tokenType,
            long expiresInSeconds
    ) {
    }
}