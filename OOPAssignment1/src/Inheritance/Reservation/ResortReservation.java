package Inheritance.Reservation;

public class ResortReservation extends Reservation {
    private String roomNum;

    @Override
    public ReservationStatus checkReservationStatus(int reservationId) {
        return null;
    }

    @Override
    public void modifyReservation(int reservationId) {

    }
}
