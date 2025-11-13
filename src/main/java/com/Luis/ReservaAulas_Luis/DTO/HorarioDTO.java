package com.Luis.ReservaAulas_Luis.DTO;

import com.Luis.ReservaAulas_Luis.entities.Horario.DiaSemana;

import java.time.LocalTime;

public record HorarioDTO(
        Long id,
        DiaSemana diaSemana,
        Integer sesionDia,
        LocalTime horaInicio,
        LocalTime horaFin
) {}