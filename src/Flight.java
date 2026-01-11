import java.time.LocalDateTime;

public class Flight {
    private String airLineCode;
    private String airlineName;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private int number;
    private Aeroport arrival;   // Association UML
    private Aeroport departure; // Association UML

    public Flight(String airLineCode, String airlineName, LocalDateTime arrivalTime,
                  LocalDateTime departureTime, int number, Aeroport arrival, Aeroport departure) {
        this.airLineCode = airLineCode;
        this.airlineName = airlineName;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.number = number;
        this.arrival = arrival;
        this.departure = departure;
    }

    public Aeroport getArrival() { return arrival; }
    public Aeroport getDeparture() { return departure; }

    @Override
    public String toString() {
        return "Vol " + airLineCode + " " + number + " (" + airlineName + ") : " +
                departure.getCode() + " -> " + arrival.getCode();
    }
}