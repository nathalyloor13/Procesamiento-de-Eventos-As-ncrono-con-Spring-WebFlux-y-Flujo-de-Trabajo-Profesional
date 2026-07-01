package edu.espe.reactive_reservations.controller;

import edu.espe.reactive_reservations.model.ReservationEvent;
import edu.espe.reactive_reservations.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ReservationEvent> getReservationStream() {

        // 1. Generación del flujo en memoria (3 válidas, 2 inválidas)
        Flux<ReservationEvent> reservations = Flux.just(
                new ReservationEvent("1", "Juan Perez", 250.0, List.of("juan@espe.edu.ec")),
                new ReservationEvent("2", "Maria Lopez", -50.0, List.of("maria@espe.edu.ec")), // Inválida (Precio <= 0)
                new ReservationEvent("3", "Carlos Andrade", 180.0, List.of("carlos@espe.edu.ec")),
                new ReservationEvent("4", "Ana Gomez", 300.0, List.of()), // Inválida (Lista de emails vacía)
                new ReservationEvent("5", "Luis Torres", 420.0, List.of("luis@espe.edu.ec"))
        );

        // 2. Reserva genérica por defecto por si el flujo quedase vacío tras el filtro
        ReservationEvent defaultReservation = new ReservationEvent(
                "0", "Pasajero Genérico", 0.0, List.of("soporte@aerolinea.com")
        );

        // 3. Encadenamiento de operadores reactivos de Project Reactor
        return reservations
                .filter(ReservationFilters.isValidReservation)  // Aplica el Predicate de la Actividad 2
                .doOnNext(ReservationFilters.logReservation)    // Aplica el Consumer de la Actividad 2 (Log en consola)
                .defaultIfEmpty(defaultReservation);            // Fallback si no pasa ningún elemento
    }
}
