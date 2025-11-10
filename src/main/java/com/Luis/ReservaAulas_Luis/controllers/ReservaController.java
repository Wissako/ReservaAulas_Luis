package com.Luis.ReservaAulas_Luis.controllers;

import com.Luis.ReservaAulas_Luis.entities.Reserva;
import com.Luis.ReservaAulas_Luis.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    /**
     * Listar todas las reservas
     * Incluir el aula reservada en cada reserva
     */
    @GetMapping
    public ResponseEntity<List<Reserva>> listarReservas() {
        List<Reserva> reservas = reservaService.obtenerTodasLasReservas();
        return ResponseEntity.ok(reservas);
    }

    /**
     * Obtener una reserva
     * Incluir el aula reservada
     */
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerReserva(@PathVariable Long id) {
        Optional<Reserva> reserva = reservaService.obtenerReservaPorId(id);
        return reserva.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Crear nueva reserva
     * Validaciones:
     * No permite solapamiento
     * No permite fechas pasadas
     * - Asistentes tienen que ser menor o igual que la capacidad del aula
     */
    @PostMapping
    public ResponseEntity<Reserva> crearReserva(@RequestBody Reserva reserva) {
        Reserva reservaCreada = reservaService.crearReserva(reserva);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaCreada);
    }

    /**
     *Actualizar una reserva
     * Aplica las mismas validaciones que al crear
     */
    @PutMapping("/{id}")
    public ResponseEntity<Reserva> actualizarReserva(
            @PathVariable Long id,
            @RequestBody Reserva reservaActualizada) {
        Reserva reserva = reservaService.actualizarReserva(id, reservaActualizada);
        return ResponseEntity.ok(reserva);
    }

    /**
     * Eliminar reserva
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReserva(@PathVariable Long id) {
        reservaService.eliminarReserva(id);
        return ResponseEntity.noContent().build();
    }
}