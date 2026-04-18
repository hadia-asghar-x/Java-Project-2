package fms;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class BookingService {

    private static final Scanner sc = new Scanner(System.in);

    // Book a flight for a passenger
    public static void bookFlight(int userId) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter flight ID to book: ");
            int flightId = Integer.parseInt(sc.nextLine());

            // Check availability
            String checkSql = "SELECT seats_available FROM flights WHERE flight_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, flightId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Flight not found.");
                return;
            }

            int seatsAvailable = rs.getInt("seats_available");
            if (seatsAvailable <= 0) {
                System.out.println("❌ No seats available.");
                return;
            }

            // Insert booking
            String insertSql = "INSERT INTO bookings (user_id, flight_id, booking_date) VALUES (?, ?, NOW())";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setInt(1, userId);
            insertStmt.setInt(2, flightId);
            int rows = insertStmt.executeUpdate();

            if (rows > 0) {
                // Decrement available seats
                String updateSql = "UPDATE flights SET seats_available = seats_available - 1 WHERE flight_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, flightId);
                updateStmt.executeUpdate();

                System.out.println("✅ Flight booked successfully!");
            } else {
                System.out.println("❌ Failed to book flight.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // View bookings for a passenger
    public static void viewBookings(int userId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT b.booking_id, f.flight_number, f.origin, f.destination, f.departure_time, b.booking_date " +
                         "FROM bookings b JOIN flights f ON b.flight_id = f.flight_id " +
                         "WHERE b.user_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- Your Bookings ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("Booking ID: " + rs.getInt("booking_id"));
                System.out.println("Flight Number: " + rs.getString("flight_number"));
                System.out.println("From: " + rs.getString("origin"));
                System.out.println("To: " + rs.getString("destination"));
                System.out.println("Departure: " + rs.getTimestamp("departure_time"));
                System.out.println("Booked On: " + rs.getTimestamp("booking_date"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No bookings found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error retrieving bookings: " + e.getMessage());
        }
    }

    // Cancel a booking
    public static void cancelBooking(int userId) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter booking ID to cancel: ");
            int bookingId = Integer.parseInt(sc.nextLine());

            // Check booking ownership
            String checkSql = "SELECT flight_id FROM bookings WHERE booking_id = ? AND user_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, bookingId);
            checkStmt.setInt(2, userId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Booking not found or unauthorized.");
                return;
            }

            int flightId = rs.getInt("flight_id");

            // Delete booking
            String deleteSql = "DELETE FROM bookings WHERE booking_id = ?";
            PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
            deleteStmt.setInt(1, bookingId);
            int rows = deleteStmt.executeUpdate();

            if (rows > 0) {
                // Increment seat availability
                String updateSql = "UPDATE flights SET seats_available = seats_available + 1 WHERE flight_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, flightId);
                updateStmt.executeUpdate();

                System.out.println("✅ Booking cancelled.");
            } else {
                System.out.println("❌ Failed to cancel booking.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
