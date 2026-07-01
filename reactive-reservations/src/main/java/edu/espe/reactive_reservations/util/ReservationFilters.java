package edu.espe.reactive_reservations.util;

import edu.espe.reactive_reservations.model.ReservationEvent;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    // Predicate: Evalúa que el precio sea mayor a 0 y que la lista de emails no esté vacía
    public static final Predicate<ReservationEvent> isValidReservation = event ->
            event.getPrice() != null && event.getPrice() > 0 &&
                    event.getEmails() != null && !event.getEmails().isEmpty();

    // Consumer: Recibe el evento y lo imprime en la consola de la aplicación
    public static final Consumer<ReservationEvent> logReservation = event ->
            System.out.println("[Procesando Evento] -> " + event);
}