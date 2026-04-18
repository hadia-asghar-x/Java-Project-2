package fms;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerService {
    private Connection conn;

    public PassengerService(Connection conn) {
        this.conn = conn;
    }

    // Book a flight for a passenger
    public boolean bookFlight(int userId, int flightId) {
        try {
            // Check if flight exists and has available seats
            String checkFlightSql = "SELECT seats_available FROM flights WHERE flight_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkFlightSql);
            checkStmt.setInt(1, flightId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Flight not found.");
                return false;
            }

            int seatsAvailable = rs.getInt("seats_available");
            if (seatsAvailable <= 0) {
                System.out.println("❌ No seats available.");
                return false;
            }

            // Book flight
            String bookSql = "INSERT INTO bookings (user_id, flight_id, booking_date) VALUES (?, ?, NOW())";
            PreparedStatement bookStmt = conn.prepareStatement(bookSql);
            bookStmt.setInt(1, userId);
            bookStmt.setInt(2, flightId);
            int rows = bookStmt.executeUpdate();

            if (rows > 0) {
                // Update seat count
                String updateSql = "UPDATE flights SET seats_available = seats_available - 1 WHERE flight_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, flightId);
                updateStmt.executeUpdate();

                System.out.println("✅ Flight booked successfully.");
                return true;
            } else {
                System.out.println("❌ Booking failed.");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error booking flight: " + e.getMessage());
            return false;
        }
    }

    // Cancel a booking
    public boolean cancelBooking(int bookingId, int userId) {
        try {
            // Check if booking belongs to the user
            String checkSql = "SELECT flight_id FROM bookings WHERE booking_id = ? AND user_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, bookingId);
            checkStmt.setInt(2, userId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Booking not found or unauthorized.");
                return false;
            }

            int flightId = rs.getInt("flight_id");

            // Delete booking
            String deleteSql = "DELETE FROM bookings WHERE booking_id = ?";
            PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
            deleteStmt.setInt(1, bookingId);
            int rowsDeleted = deleteStmt.executeUpdate();

            if (rowsDeleted > 0) {
                // Increase seat count
                String updateSql = "UPDATE flights SET seats_available = seats_available + 1 WHERE flight_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, flightId);
                updateStmt.executeUpdate();

                System.out.println("✅ Booking cancelled.");
                return true;
            } else {
                System.out.println("❌ Failed to cancel booking.");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error cancelling booking: " + e.getMessage());
            return false;
        }
    }

    // View all bookings for a passenger
    public List<Booking> viewBookings(int userId) {
        List<Booking> bookings = new ArrayList<>();
        try {
            String sql = "SELECT b.booking_id, b.flight_id, f.flight_number, f.origin, f.destination, f.departure_time " +
                         "FROM bookings b JOIN flights f ON b.flight_id = f.flight_id " +
                         "WHERE b.user_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int bookingId = rs.getInt("booking_id");
                int flightId = rs.getInt("flight_id");
                String flightNumber = rs.getString("flight_number");
                String origin = rs.getString("origin");
                String destination = rs.getString("destination");
                Timestamp departureTime = rs.getTimestamp("departure_time");

                Booking booking = new Booking(bookingId, userId, flightId, flightNumber, origin, destination, departureTime);
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error retrieving bookings: " + e.getMessage());
        }
        return bookings;
    }
}
