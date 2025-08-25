package com.hector.forge.mssecproducts.dto;

public record AuthResponseDTO(
        String jwt,
        Long expiresIn,
        UserSummaryDTO user
) {
    public record UserSummaryDTO(
            Long id,
            String email,
            String rol
    ) {}
}