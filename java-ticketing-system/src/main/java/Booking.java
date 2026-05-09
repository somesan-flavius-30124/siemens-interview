import java.util.UUID;

public class Booking {
    private String bookingId;
    private String email;
    private String trainId;
    private int tickets;
    private String fromStation;
    private String toStation;

    public Booking(String email, String trainId, int tickets, String fromStation, String toStation) {
        this.bookingId = UUID.randomUUID().toString().substring(0, 8);
        this.email = email;
        this.trainId = trainId;
        this.tickets = tickets;
        this.fromStation = fromStation;
        this.toStation = toStation;
    }

    public String getBookingId() { return bookingId; }
    public String getEmail() { return email; }
    public String getTrainId() { return trainId; }
    public int getTickets() { return tickets; }
    public String getFromStation() { return fromStation; }
    public String getToStation() { return toStation; }
}