import java.util.List;

public class Train {
    private String trainId;
    private int capacity;
    private int bookedSeats;
    private int delayMinutes;
    private List<RouteStop> schedule;

    public Train(String trainId, int capacity, List<RouteStop> schedule) {
        this.trainId = trainId;
        this.capacity = capacity;
        this.schedule = schedule;
        this.bookedSeats = 0;
        this.delayMinutes = 0;
    }

    public int getAvailableSeats() {
        return capacity - bookedSeats;
    }

    public void addBookedSeats(int num) {
        this.bookedSeats += num;
    }

    public RouteStop getStop(String stationName) {
        for (RouteStop stop : schedule) {
            if (stop.getStationName().equals(stationName)) return stop;
        }
        return null;
    }

    public String getTrainId() { return trainId; }
    public List<RouteStop> getSchedule() { return schedule; }
    public void setDelayMinutes(int minutes) { this.delayMinutes = minutes; }
}