
package org.biller.modules.user.dto;

import java.time.Instant;

import org.biller.modules.user.model.Role;

public record UserResponse(
    Long id,
    String username,
    String email,
    Role role,
    Instant createdAt
) {}
