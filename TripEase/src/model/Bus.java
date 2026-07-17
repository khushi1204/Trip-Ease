package model;
import java.sql.Time;
public class Bus {

    private int busId;
    private String busName;
    private String source;
    private String destination;
    private Time departureTime;
    private int totalSeats;
    private double ticketPrice;

    // Default Constructor
    public Bus() {
    }

    // Parameterized Constructor
    public Bus(int busId, String busName, String source,
               String destination, Time departureTime,
               int totalSeats, double ticketPrice) {

        this.busId = busId;
        this.busName = busName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.ticketPrice = ticketPrice;
    }

    // Getters

    public int getBusId() {
        return busId;
    }

    public String getBusName() {
        return busName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public Time getDepartureTime() {
        return departureTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    // Setters

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public void setBusName(String busName) {
        this.busName = busName;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDepartureTime(Time departureTime) {
        this.departureTime = departureTime;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}