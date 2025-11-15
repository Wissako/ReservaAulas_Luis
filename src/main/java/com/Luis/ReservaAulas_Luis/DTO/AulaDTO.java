package com.Luis.ReservaAulas_Luis.DTO;

public record AulaDTO(
        Long id,
        String nombre,
        Integer capacidad,
        Boolean esAulaDeOrdenadores,
        Integer numeroOrdenadores
) {}