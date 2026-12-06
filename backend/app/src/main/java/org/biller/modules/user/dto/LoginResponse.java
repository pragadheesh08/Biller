package org.biller.modules.user.dto;
 
public record LoginResponse(
    String accessToken,
    String tokenType
) {}