package com.example.springbootproject.security;

import com.example.springbootproject.dto.UserRegistrationRequestDto;
import com.example.springbootproject.dto.UserResponseDto;
import com.example.springbootproject.exception.RegistrationException;
import com.example.springbootproject.mapper.UserMapper;
import com.example.springbootproject.model.User;
import com.example.springbootproject.repository.user.UserRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRegistrationServiceImpl implements UserRegistrationService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto register(UserRegistrationRequestDto request)
            throws RegistrationException {
        User user = userMapper.convertFromDtoToModel(request);
        Optional<User> userOptional = userRepository.findByEmail(request.email());
        if (userOptional.isPresent()) {
            throw new RegistrationException("The user with the email specified already exists");
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        User savedUser = userRepository.save(user);
        return userMapper.convertFromModelToDto(savedUser);
    }
}
