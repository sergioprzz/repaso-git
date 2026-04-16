package Despues;

public class Ticket {
    private TicketStatus status;

    public Ticket(TicketStatus status) {
        this.status = status;
    }

    public boolean isClosed() {
        return status == TicketStatus.CLOSED || status == TicketStatus.DONE;
    }
}
