package com.example.springbootproject.dto;

import com.example.springbootproject.validation.FieldMatch;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@FieldMatch
public record UserRegistrationRequestDto(
        @NotBlank
        @Email
        @Size(min = 10, max = 20, message = "The email length should "
                + "be from 10 to 20 characters long")
        String email,
        @NotBlank
        @Size(min = 8, max = 20, message = "The password length "
                + "should be from 8 to 20 characters long")
        String password,
        @NotBlank
        String repeatPassword,
        @NotBlank
        @Size(min = 2, message = "The firstname length "
                + "should be at least 2 characters long")
        String firstName,
        @NotBlank
        @Size(min = 2, message = "The lastname length "
                + "should be at least 2 characters long")
        String lastName,
        String shippingAddress) {
}
