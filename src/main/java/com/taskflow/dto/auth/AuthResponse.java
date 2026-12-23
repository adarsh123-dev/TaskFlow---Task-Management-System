package com.taskflow.dto.auth;

public record AuthResponse(

    String accessToken,
    String tokenType,
    long expiresIn,
    Long userId,
    String name,
    String email

) {
}