package com.example.springbootproject.dto;

import com.example.springbootproject.validation.FieldMatch;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@FieldMatch
public record UserRegistrationRequestDto(
        @NotBlank
        @Email
        @Size(min = 10, max = 20, message = "The email length should "
                + "be from 10 to 20 characters long")
        @Schema(description = "User's email", example = "example@google.com")
        String email,
        @NotBlank
        @Size(min = 8, max = 20, message = "The password length "
                + "should be from 8 to 20 characters long")
        @Schema(description = "User's password", example = "password123")
        String password,
        @NotBlank
        @Schema(description = "Repeated user's password")
        String repeatPassword,
        @NotBlank
        @Size(min = 2, message = "The firstname length "
                + "should be at least 2 characters long")
        @Schema(description = "User's first name", example = "Alice")
        String firstName,
        @NotBlank
        @Size(min = 2, message = "The lastname length "
                + "should be at least 2 characters long")
        @Schema(description = "User's last name", example = "Johnson")
        String lastName,
        String shippingAddress) {
}
