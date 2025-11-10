package com.Luis.ReservaAulas_Luis.controllers;

import com.Luis.ReservaAulas_Luis.entities.*;
import com.Luis.ReservaAulas_Luis.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/aulas")
@CrossOrigin(origins = "*")
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @Autowired
    private ReservaService reservaService;

    /**
     * listar todas las aulas
     */
    @GetMapping
    public ResponseEntity<List<Aula>> listarAulas(
            @RequestParam(required = false) Integer capacidad,
            @RequestParam(required = false) Boolean ordenadores) {

        List<Aula> aulas;

        if (capacidad != null && ordenadores != null && ordenadores) {
            // Filtrar por capacidad y ordenadores
            aulas = aulaService.obtenerAulasConOrdenadoresYCapacidad(capacidad);
        } else if (capacidad != null) {
            // Filtrar solo por capacidad
            aulas = aulaService.obtenerAulasPorCapacidad(capacidad);
        } else if (ordenadores != null && ordenadores) {
            // Filtrar solo por ordenadores
            aulas = aulaService.obtenerAulasConOrdenadores();
        } else {
            // Listar todas
            aulas = aulaService.obtenerTodasLasAulas();
        }

        return ResponseEntity.ok(aulas);
    }

    /**
     * Obtener datos de un aula
     */
    @GetMapping("/{id}")
    public ResponseEntity<Aula> obtenerAula(@PathVariable Long id) {
        Optional<Aula> aula = aulaService.obtenerAulaPorId(id);
        return aula.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Crear nueva aula
     */
    @PostMapping
    public ResponseEntity<Aula> crearAula(@RequestBody Aula aula) {
        Aula aulaCreada = aulaService.crearAula(aula);
        return ResponseEntity.status(HttpStatus.CREATED).body(aulaCreada);
    }

    /**
     *  Modificar aula
     */
    @PutMapping("/{id}")
    public ResponseEntity<Aula> actualizarAula(
            @PathVariable Long id,
            @RequestBody Aula aulaActualizada) {
        Aula aula = aulaService.actualizarAula(id, aulaActualizada);
        return ResponseEntity.ok(aula);
    }

    /**
     * Eliminar un aula
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAula(@PathVariable Long id) {
        aulaService.eliminarAula(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Ver reservas de un aula
     */
    @GetMapping("/{id}/reservas")
    public ResponseEntity<List<Reserva>> obtenerReservasAula(@PathVariable Long id) {
        List<Reserva> reservas = reservaService.obtenerReservasPorAula(id);
        return ResponseEntity.ok(reservas);
    }

    /**
     *Ver reservas de proximos dias de un aula
     */
    @GetMapping("/{id}/reservas-futuras")
    public ResponseEntity<List<Reserva>> obtenerReservasFuturasAula(@PathVariable Long id) {
        List<Reserva> reservas = reservaService.obtenerReservasFuturas(id);
        return ResponseEntity.ok(reservas);
    }
}