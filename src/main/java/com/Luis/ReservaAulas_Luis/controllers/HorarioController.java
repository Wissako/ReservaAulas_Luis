package com.Luis.ReservaAulas_Luis.controllers;

import com.Luis.ReservaAulas_Luis.entities.Horario;
import com.Luis.ReservaAulas_Luis.repository.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioRepository horarioRepository;

    /**
     *Lista de todos los horarios
     */
    @GetMapping
    public ResponseEntity<List<Horario>> listarHorarios() {
        List<Horario> horarios = horarioRepository.findAll();
        return ResponseEntity.ok(horarios);
    }

    /**
     * Obtener un horario por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Horario> obtenerHorario(@PathVariable Long id) {
        Optional<Horario> horario = horarioRepository.findById(id);
        return horario.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Crear nuevo horario
     */
    @PostMapping
    public ResponseEntity<Horario> crearHorario(@RequestBody Horario horario) {
        Horario horarioCreado = horarioRepository.save(horario);
        return ResponseEntity.status(HttpStatus.CREATED).body(horarioCreado);
    }

    /**
     * Actualizar un horario
     */
    @PutMapping("/{id}")
    public ResponseEntity<Horario> actualizarHorario(
            @PathVariable Long id,
            @RequestBody Horario horarioActualizado) {
        Optional<Horario> horarioExistente = horarioRepository.findById(id);

        if (horarioExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Horario horario = horarioExistente.get();
        horario.setDiaSemana(horarioActualizado.getDiaSemana());
        horario.setSesionDia(horarioActualizado.getSesionDia());
        horario.setHoraInicio(horarioActualizado.getHoraInicio());
        horario.setHoraFin(horarioActualizado.getHoraFin());

        Horario horarioGuardado = horarioRepository.save(horario);
        return ResponseEntity.ok(horarioGuardado);
    }

    /**
     *Eliminar un horario
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHorario(@PathVariable Long id) {
        if (!horarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        horarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * horarios por día de la semana
     */
    @GetMapping("/dia/{diaSemana}")
    public ResponseEntity<List<Horario>> obtenerHorariosPorDia(
            @PathVariable Horario.DiaSemana diaSemana) {
        List<Horario> horarios = horarioRepository.findByDiaSemana(diaSemana);
        return ResponseEntity.ok(horarios);
    }

    /**
     *Obtener horarios por sesión del día
     */
    @GetMapping("/sesion/{sesionDia}")
    public ResponseEntity<List<Horario>> obtenerHorariosPorSesion(
            @PathVariable int sesionDia) {
        List<Horario> horarios = horarioRepository.findBySesionDia(sesionDia);
        return ResponseEntity.ok(horarios);
    }
}