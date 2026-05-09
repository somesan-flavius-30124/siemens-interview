import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TrainTicketingApp app = new TrainTicketingApp();

        List<RouteStop> route1 = Arrays.asList(
                new RouteStop("Station A", "09:50", "10:00"),
                new RouteStop("Station B", "11:00", "11:15"),
                new RouteStop("Station C", "12:00", "12:10")
        );
        app.adminAddTrain(new Train("TRN1", 50, route1));

        List<RouteStop> route2 = Arrays.asList(
                new RouteStop("Station A", "08:50", "09:00"),
                new RouteStop("Station B", "10:30", "10:45")
        );
        app.adminAddTrain(new Train("TRN2", 100, route2));

        List<RouteStop> route3 = Arrays.asList(
                new RouteStop("Station B", "10:50", "11:00"),
                new RouteStop("Station D", "13:00", "13:15")
        );
        app.adminAddTrain(new Train("TRN3", 30, route3));

        app.findRoutes("Station A", "Station C");
        app.findRoutes("Station A", "Station D");
        app.findRoutes("Station C", "Station A");

        System.out.println("\n--- Booking Attempts ---");
        app.bookTicket("alice@example.com", "TRN1", 2, "Station A", "Station C");
        app.bookTicket("bob@example.com", "TRN1", 100, "Station A", "Station B"); // Overbooking test

        app.adminShowBookings("TRN1");

        app.adminSetDelay("TRN1", 45);
    }
}