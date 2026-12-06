package org.biller.modules.user.dto;

public record LoginRequest(
    String username,
    String password
) {}
