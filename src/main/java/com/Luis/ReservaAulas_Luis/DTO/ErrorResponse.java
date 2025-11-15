package com.Luis.ReservaAulas_Luis.DTO;

public record ErrorResponse(
        String mensaje,
        int status,
        String timestamp
) {}