package Inheritance.Reservation;

public class RailwayReservation extends Reservation {
    private String seatNum;

    @Override
    public ReservationStatus checkReservationStatus(int reservationId) {
        return null;
    }

    @Override
    public void modifyReservation(int reservationId) {

    }
}
