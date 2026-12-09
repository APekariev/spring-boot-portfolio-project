package com.example.springbootproject.service;

import com.example.springbootproject.dto.UserResponseDto;
import com.example.springbootproject.exception.EntityNotFoundException;
import com.example.springbootproject.mapper.UserMapper;
import com.example.springbootproject.model.User;
import com.example.springbootproject.repository.user.UserRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponseDto getUserByEmail(String email) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        User user = userOptional.orElseThrow(()
                -> new EntityNotFoundException("User with such email is not found"));
        return userMapper.convertFromModelToDto(user);
    }
}
