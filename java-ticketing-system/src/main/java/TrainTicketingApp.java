import java.util.*;
public class TrainTicketingApp {
    private Map<String, Train> trains = new HashMap<>();
    private List<Booking> bookings = new ArrayList<>();

    public void bookTicket(String email, String trainId, int numTickets, String fromStation, String toStation) {
        Train train = trains.get(trainId);
        if (train == null) {
            System.out.println("Booking failed: Train " + trainId + " does not exist.");
            return;
        }

        if (train.getAvailableSeats() < numTickets) {
            System.out.println("Booking failed: Train " + trainId + " does not have enough capacity.");
            return;
        }

        RouteStop from = train.getStop(fromStation);
        RouteStop to = train.getStop(toStation);

        if (from == null || to == null || train.getSchedule().indexOf(from) >= train.getSchedule().indexOf(to)) {
            System.out.println("Booking failed: Invalid route " + fromStation + " -> " + toStation + " on train " + trainId);
            return;
        }

        train.addBookedSeats(numTickets);
        Booking newBooking = new Booking(email, trainId, numTickets, fromStation, toStation);
        bookings.add(newBooking);

        System.out.println("Booking successful!");
        System.out.println("📧 [EMAIL SENT TO " + email + "]: Confirmation: " + numTickets + " ticket(s) booked on train " + trainId + " from " + fromStation + " to " + toStation + ".");
    }

    public void findRoutes(String fromStation, String toStation) {
        System.out.println("\n--- Search Results: " + fromStation + " -> " + toStation + " ---");
        boolean foundRoute = false;

        for (Train train : trains.values()) {
            RouteStop from = train.getStop(fromStation);
            RouteStop to = train.getStop(toStation);

            if (from != null && to != null && train.getSchedule().indexOf(from) < train.getSchedule().indexOf(to)) {
                System.out.println("DIRECT: Train " + train.getTrainId() +
                        " departs " + fromStation + " at " + from.getDepartureTime() +
                        ", arrives " + toStation + " at " + to.getArrivalTime());
                foundRoute = true;
            }
        }

        for (Train train1 : trains.values()) {
            RouteStop from1 = train1.getStop(fromStation);
            if (from1 == null) continue;

            for (RouteStop transferNode : train1.getSchedule()) {
                if (train1.getSchedule().indexOf(transferNode) <= train1.getSchedule().indexOf(from1)) continue;

                for (Train train2 : trains.values()) {
                    if (train1.getTrainId().equals(train2.getTrainId())) continue;

                    RouteStop from2 = train2.getStop(transferNode.getStationName());
                    RouteStop to2 = train2.getStop(toStation);

                    if (from2 != null && to2 != null && train2.getSchedule().indexOf(from2) < train2.getSchedule().indexOf(to2)) {
                        // Check if time allows changeover
                        if (from2.getDepartureTime().isAfter(transferNode.getArrivalTime())) {
                            System.out.println("CHANGEOVER: \n  1. Train " + train1.getTrainId() + " departs " + fromStation + " at " + from1.getDepartureTime() + " -> arrives " + transferNode.getStationName() + " at " + transferNode.getArrivalTime());
                            System.out.println("  2. Change to Train " + train2.getTrainId() + " departing " + transferNode.getStationName() + " at " + from2.getDepartureTime() + " -> arriving " + toStation + " at " + to2.getArrivalTime());
                            foundRoute = true;
                        }
                    }
                }
            }
        }

        if (!foundRoute) {
            System.out.println("Error: No possible link found between " + fromStation + " and " + toStation + ".");
        }
    }

    public void adminAddTrain(Train train) {
        trains.put(train.getTrainId(), train);
        System.out.println("[Admin] Added train: " + train.getTrainId());
    }

    public void adminRemoveTrain(String trainId) {
        trains.remove(trainId);
        System.out.println("[Admin] Removed train: " + trainId);
    }

    public void adminShowBookings(String trainId) {
        System.out.println("\n--- Bookings for Train " + trainId + " ---");
        boolean found = false;
        for (Booking b : bookings) {
            if (b.getTrainId().equals(trainId)) {
                System.out.println("ID: " + b.getBookingId() + " | User: " + b.getEmail() + " | Tickets: " + b.getTickets() + " | Route: " + b.getFromStation() + " -> " + b.getToStation());
                found = true;
            }
        }
        if (!found) System.out.println("No bookings found.");
    }

    public void adminSetDelay(String trainId, int minutes) {
        Train train = trains.get(trainId);
        if (train == null) return;

        train.setDelayMinutes(minutes);
        System.out.println("\n[Admin] Train " + trainId + " is delayed by " + minutes + " minutes.");

        Set<String> notifiedEmails = new HashSet<>();
        for (Booking b : bookings) {
            if (b.getTrainId().equals(trainId) && !notifiedEmails.contains(b.getEmail())) {
                System.out.println("📧 [EMAIL SENT TO " + b.getEmail() + "]: Alert: Your train " + trainId + " has been delayed by " + minutes + " minutes.");
                notifiedEmails.add(b.getEmail());
            }
        }
    }
}