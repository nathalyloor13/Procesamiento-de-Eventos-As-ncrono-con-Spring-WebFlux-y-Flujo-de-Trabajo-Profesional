package edu.espe.reactive_reservations.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ReservationEvent {
    private final String id;
    private final String passengerName;
    private final Double price;
    private final List<String> emails;

    // Constructor con copia defensiva estricta
    public ReservationEvent(String id, String passengerName, Double price, List<String> emails) {
        this.id = id;
        this.passengerName = passengerName;
        this.price = price;
        // Copia defensiva: si la lista externa se modifica más tarde, no afectará nuestro objeto
        this.emails = emails != null ? new ArrayList<>(emails) : new ArrayList<>();
    }

    // Getters limpios (Sin setters para evitar mutaciones)
    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Double getPrice() {
        return price;
    }

    // Getter con envoltura inmutable para evitar que se agreguen/eliminen elementos externamente
    public List<String> getEmails() {
        return Collections.unmodifiableList(emails);
    }

    @Override
    public String toString() {
        return "ReservationEvent{" +
                "id='" + id + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", price=" + price +
                ", emails=" + emails +
                '}';
    }
}