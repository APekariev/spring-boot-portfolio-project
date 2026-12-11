package com.example.springbootproject.validation;

import com.example.springbootproject.dto.UserRegistrationRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Objects;

public class FieldMatchValidator implements ConstraintValidator<FieldMatch,
        UserRegistrationRequestDto> {

    @Override
    public boolean isValid(UserRegistrationRequestDto userRegistrationRequestDto,
                           ConstraintValidatorContext constraintValidatorContext) {
        if (userRegistrationRequestDto == null) {
            return true;
        }

        return Objects.equals(userRegistrationRequestDto.password(),
                userRegistrationRequestDto.repeatPassword());
    }
}
