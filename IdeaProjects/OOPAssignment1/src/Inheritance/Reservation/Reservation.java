package Inheritance.Reservation;

import java.time.LocalDate;

public abstract class Reservation {
    private int reservationId;
    private String custName;
    private LocalDate date;

    public abstract ReservationStatus checkReservationStatus(int reservationId);
    public abstract void modifyReservation(int reservationId);
}
