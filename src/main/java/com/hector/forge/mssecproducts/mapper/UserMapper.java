package com.hector.forge.mssecproducts.mapper;

import com.hector.forge.mssecproducts.dto.UserRequestDTO;
import com.hector.forge.mssecproducts.dto.UserResponseDTO;
import com.hector.forge.mssecproducts.model.User;

public class UserMapper {
    public static User toUserEntity(UserRequestDTO userRequestDTO){
        return User.builder()
                .id(userRequestDTO.id())
                .name(userRequestDTO.name())
                .surname(userRequestDTO.surname())
                .dni(userRequestDTO.dni())
                .phone(userRequestDTO.phone())
                .email(userRequestDTO.email())
                .password(userRequestDTO.password())
                .build();
    }

    public static UserResponseDTO toUserResponseDto(User user){
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getSurname(),
                user.getDni(),
                user.getPhone(),
                user.getEmail(),
                user.getPassword(),
                user.isActive()
        );
    }
}
