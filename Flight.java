package fms;

import java.sql.Timestamp;

public class Flight {
    private int flight_id;
    private String flight_number;
    private String origin;
    private String destination;
    private Timestamp departure_time;
    private Timestamp arrival_time;
    private int seats_available;

    public Flight(int flight_id, String flight_number, String origin, String destination, Timestamp departure_time, Timestamp arrival_time, int seats_available) {
        this.flight_id = flight_id;
        this.flight_number = flight_number;
        this.origin = origin;
        this.destination = destination;
        this.departure_time = departure_time;
        this.arrival_time = arrival_time;
        this.seats_available = seats_available;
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

    public Timestamp getArrival_time() {
        return arrival_time;
    }

    public void setArrival_time(Timestamp arrival_time) {
        this.arrival_time = arrival_time;
    }

    public int getSeats_available() {
        return seats_available;
    }

    public void setSeats_available(int seats_available) {
        this.seats_available = seats_available;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flight_id=" + flight_id +
                ", flight_number='" + flight_number + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", departure_time=" + departure_time +
                ", arrival_time=" + arrival_time +
                ", seats_available=" + seats_available +
                '}';
    }
}
