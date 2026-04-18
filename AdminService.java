package fms;

import java.sql.*;
import java.util.Scanner;

public class AdminService {
    private static final Scanner sc = new Scanner(System.in);

    // Add a new flight
    public static void addFlight() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter flight number: ");
            String flightNumber = sc.nextLine();
            System.out.print("Enter origin: ");
            String origin = sc.nextLine();
            System.out.print("Enter destination: ");
            String destination = sc.nextLine();
            System.out.print("Enter departure time (YYYY-MM-DD HH:MM:SS): ");
            String departureTime = sc.nextLine();
            System.out.print("Enter arrival time (YYYY-MM-DD HH:MM:SS): ");
            String arrivalTime = sc.nextLine();
            System.out.print("Enter total seats available: ");
            int seats = Integer.parseInt(sc.nextLine());

            String sql = "INSERT INTO flights (flight_number, origin, destination, departure_time, arrival_time, seats_available) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, flightNumber);
            stmt.setString(2, origin);
            stmt.setString(3, destination);
            stmt.setString(4, departureTime);
            stmt.setString(5, arrivalTime);
            stmt.setInt(6, seats);
            stmt.executeUpdate();

            System.out.println("✅ Flight added successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error adding flight: " + e.getMessage());
        }
    }

    // View all flights
    public static void viewFlights() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM flights";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- All Flights ---");
            while (rs.next()) {
                System.out.println("Flight ID: " + rs.getInt("flight_id"));
                System.out.println("Flight Number: " + rs.getString("flight_number"));
                System.out.println("From: " + rs.getString("origin"));
                System.out.println("To: " + rs.getString("destination"));
                System.out.println("Departure: " + rs.getTimestamp("departure_time"));
                System.out.println("Arrival: " + rs.getTimestamp("arrival_time"));
                System.out.println("Seats Available: " + rs.getInt("seats_available"));
                System.out.println("------------------------");
            }
        } catch (Exception e) {
            System.out.println("❌ Error viewing flights: " + e.getMessage());
        }
    }

    // Update an existing flight
    public static void updateFlight() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter flight ID to update: ");
            int flightId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new flight number: ");
            String flightNumber = sc.nextLine();
            System.out.print("Enter new origin: ");
            String origin = sc.nextLine();
            System.out.print("Enter new destination: ");
            String destination = sc.nextLine();
            System.out.print("Enter new departure time (YYYY-MM-DD HH:MM:SS): ");
            String departureTime = sc.nextLine();
            System.out.print("Enter new arrival time (YYYY-MM-DD HH:MM:SS): ");
            String arrivalTime = sc.nextLine();
            System.out.print("Enter new seats available: ");
            int seats = Integer.parseInt(sc.nextLine());

            String sql = "UPDATE flights SET flight_number = ?, origin = ?, destination = ?, departure_time = ?, arrival_time = ?, seats_available = ? WHERE flight_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, flightNumber);
            stmt.setString(2, origin);
            stmt.setString(3, destination);
            stmt.setString(4, departureTime);
            stmt.setString(5, arrivalTime);
            stmt.setInt(6, seats);
            stmt.setInt(7, flightId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Flight updated successfully!");
            } else {
                System.out.println("❌ Flight ID not found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error updating flight: " + e.getMessage());
        }
    }

    // Delete a flight
    public static void deleteFlight() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter flight ID to delete: ");
            int flightId = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM flights WHERE flight_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, flightId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Flight deleted successfully!");
            } else {
                System.out.println("❌ Flight ID not found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error deleting flight: " + e.getMessage());
        }
    }

    // Cancel a passenger booking
    public static void cancelBooking() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter booking ID to cancel: ");
            int bookingId = Integer.parseInt(sc.nextLine());

            // Get the flight ID before deleting booking
            String selectSql = "SELECT flight_id FROM bookings WHERE booking_id = ?";
            PreparedStatement selectStmt = conn.prepareStatement(selectSql);
            selectStmt.setInt(1, bookingId);
            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {
                int flightId = rs.getInt("flight_id");

                // Delete the booking
                String deleteSql = "DELETE FROM bookings WHERE booking_id = ?";
                PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
                deleteStmt.setInt(1, bookingId);
                deleteStmt.executeUpdate();

                // Increase seat availability
                String updateSql = "UPDATE flights SET seats_available = seats_available + 1 WHERE flight_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, flightId);
                updateStmt.executeUpdate();

                System.out.println("✅ Booking cancelled successfully!");
            } else {
                System.out.println("❌ Booking not found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error cancelling booking: " + e.getMessage());
        }
    }
}
