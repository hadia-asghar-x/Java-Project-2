package fms;

import java.sql.Timestamp;

public class Booking {
    private int booking_id;
    private int user_id;
    private int flight_id;
    private String flight_number;
    private String origin;
    private String destination;
    private Timestamp departure_time;

    public Booking(int booking_id, int user_id, int flight_id, String flight_number, String origin, String destination, Timestamp departure_time) {
        this.booking_id = booking_id;
        this.user_id = user_id;
        this.flight_id = flight_id;
        this.flight_number = flight_number;
        this.origin = origin;
        this.destination = destination;
        this.departure_time = departure_time;
    }

    public int getBooking_id() {
        return booking_id;
    }

    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getFlight_id() {
        return flight_id;
    }

    public void setFlight_id(int flight_id) {
        this.flight_id = flight_id;
    }

    public String getFlight_number() {
        return flight_number;
    }

    public void setFlight_number(String flight_number) {
        this.flight_number = flight_number;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Timestamp getDeparture_time() {
        return departure_time;
    }

    public void setDeparture_time(Timestamp departure_time) {
        this.departure_time = departure_time;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "booking_id=" + booking_id +
                ", user_id=" + user_id +
                ", flight_id=" + flight_id +
                ", flight_number='" + flight_number + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", departure_time=" + departure_time +
                '}';
    }
}
