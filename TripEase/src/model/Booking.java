package model;

public class Booking {

    private int bookingId;
    private int userId;
    private int busId;
    private String journeyDate;
    private int numberOfSeats;
    private double totalFare;

    // Default Constructor
    public Booking() {
    }

    // Parameterized Constructor
    public Booking(int bookingId, int userId, int busId,
                   String journeyDate, int numberOfSeats, double totalFare) {

        this.bookingId = bookingId;
        this.userId = userId;
        this.busId = busId;
        this.journeyDate = journeyDate;
        this.numberOfSeats = numberOfSeats;
        this.totalFare = totalFare;
    }

    // Getters

    public int getBookingId() {
        return bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBusId() {
        return busId;
    }

    public String getJourneyDate() {
        return journeyDate;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public double getTotalFare() {
        return totalFare;
    }

    // Setters

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public void setJourneyDate(String journeyDate) {
        this.journeyDate = journeyDate;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public void setTotalFare(double totalFare) {
        this.totalFare = totalFare;
    }
}