package com.Luis.ReservaAulas_Luis.DTO;

public record AuthResponse(
        String token,
        String tipo,
        String email,
        String roles
) {
    public AuthResponse(String token, String email, String roles) {
        this(token, "Bearer", email, roles);
    }
}