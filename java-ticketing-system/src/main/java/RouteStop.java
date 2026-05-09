import java.time.LocalTime;

public class RouteStop {
    private String stationName;
    private LocalTime arrivalTime;
    private LocalTime departureTime;

    public RouteStop(String stationName, String arrivalTime, String departureTime) {
        this.stationName = stationName;
        this.arrivalTime = LocalTime.parse(arrivalTime);
        this.departureTime = LocalTime.parse(departureTime);
    }

    public String getStationName() { return stationName; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public LocalTime getDepartureTime() { return departureTime; }
}