package com.example.springbootproject.security;

import com.example.springbootproject.dto.UserRegistrationRequestDto;
import com.example.springbootproject.dto.UserResponseDto;
import com.example.springbootproject.exception.RegistrationException;

public interface UserRegistrationService {

    UserResponseDto register(UserRegistrationRequestDto request) throws RegistrationException;
}
