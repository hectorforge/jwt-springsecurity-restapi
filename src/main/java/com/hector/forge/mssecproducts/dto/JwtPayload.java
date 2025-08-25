package com.hector.forge.mssecproducts.dto;

import java.time.Instant;
import java.util.UUID;

public record JwtPayload(
        String sub,
        String name,
        String email,
        String rol,
        Instant iat,
        Instant exp
) {
}
