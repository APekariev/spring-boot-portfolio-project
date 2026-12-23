package com.example.springbootproject.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserLoginRequestDto(
        @NotBlank
        @Email
        @Size(min = 8, max = 20, message = "The email length "
                + "should be from 8 to 20 characters long")
        @Schema(description = "user's email", example = "johnwhite91@google.com")
        String email,
        @NotBlank
        @Size(min = 8, max = 20, message = "The password length "
                + "should be from 8 to 20 characters long")
        @Schema(description = "user's password", example = "john1567{}")
        String password) {
}
