package com.example.springbootproject.service;

import com.example.springbootproject.dto.UserResponseDto;

public interface UserService {

    UserResponseDto getUserByEmail(String email);

}
