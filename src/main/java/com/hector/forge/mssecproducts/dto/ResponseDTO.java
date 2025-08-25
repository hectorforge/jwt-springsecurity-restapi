package com.hector.forge.mssecproducts.dto;

import java.time.Instant;
import java.time.LocalDateTime;

public record ResponseDTO(
        int status,
        String message,
        LocalDateTime timestamp
) {
}
