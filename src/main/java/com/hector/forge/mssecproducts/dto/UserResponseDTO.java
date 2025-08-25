package com.hector.forge.mssecproducts.dto;

public record UserResponseDTO(
        Long id,
        String name,
        String surname,
        String dni,
        String phone,
        String email,
        String password,
        boolean isActive
) {
}