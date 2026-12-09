package com.example.springbootproject.mapper;

import com.example.springbootproject.config.MapperConfig;
import com.example.springbootproject.dto.UserRegistrationRequestDto;
import com.example.springbootproject.dto.UserResponseDto;
import com.example.springbootproject.model.User;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface UserMapper {

    UserResponseDto convertFromModelToDto(User user);

    User convertFromDtoToModel(UserRegistrationRequestDto userRequestDto);
}
