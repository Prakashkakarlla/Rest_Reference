package com.prakash.rest_reference.dto;

import com.prakash.rest_reference.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public class UserDtos {

    private UserDtos() {
    }

    public record UserResponse(
            Long id,
            String name,
            String email,
            User.Status status,
            Instant createdAt
    ) {
    }

    public record CreateUserRequest(
            @NotBlank(message = "name is required")
            @Size(max = 120) String name,

            @NotBlank(message = "email is required")
            @Email(message = "email must be valid") String email,

            User.Status status
    ) {
    }

    public record UpdateUserRequest(
            @NotBlank @Size(max = 120) String name,
            @NotBlank @Email String email,
            User.Status status
    ) {
    }
}