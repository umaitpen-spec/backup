package model;

import java.time.LocalDate;
import java.util.UUID;

public class Ticket {
    private UUID ticketId;
    private LocalDate inTime;
    private LocalDate outTime;
    private Vechile vechile;

    public Ticket(Vechile vechile) {
        this.ticketId = UUID.randomUUID();
        this.vechile = vechile;
        this.inTime = LocalDate.now();
        this.outTime = null;
    }
}
