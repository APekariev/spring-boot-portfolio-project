package com.example.springbootproject.security;

import com.example.springbootproject.dto.UserRegistrationRequestDto;
import com.example.springbootproject.dto.UserResponseDto;
import com.example.springbootproject.exception.RegistrationException;
import com.example.springbootproject.mapper.UserMapper;
import com.example.springbootproject.model.Role;
import com.example.springbootproject.model.RoleName;
import com.example.springbootproject.model.User;
import com.example.springbootproject.repository.role.RoleRepository;
import com.example.springbootproject.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public UserResponseDto register(UserRegistrationRequestDto request)
            throws RegistrationException {
        if (userRepository.existsByEmail(request.email())) {
            throw new RegistrationException("The user with the email "
                    + request.email() + " already exists");
        }
        User user = userMapper.convertFromDtoToModel(request);
        String encodedPassword = passwordEncoder.encode(request.password());
        user.setPassword(encodedPassword);
        Role userRole = roleRepository.findByName(RoleName.USER)
                .orElseThrow(() -> new IllegalStateException(
                        "Default USER role does not exist"));
        user.getRoles().add(userRole);
        User savedUser = userRepository.save(user);
        return userMapper.convertFromModelToDto(savedUser);
    }
}
