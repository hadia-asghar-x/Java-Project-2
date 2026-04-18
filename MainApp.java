package fms;

import java.util.Scanner;

public class MainApp {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Flight Management System ===");
            System.out.println("1. Admin");
            System.out.println("2. Passenger");
            System.out.println("3. Exit");
            System.out.print("Select user type: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    handleAdmin();
                    break;
                case "2":
                    handlePassenger();
                    break;
                case "3":
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void handleAdmin() {
        System.out.println("\n--- Admin Portal ---");
        System.out.println("1. Signup");
        System.out.println("2. Login");
        System.out.print("Choice: ");
        String choice = sc.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            boolean success = AuthService.signup(username, password, "admin");
            System.out.println(success ? "✅ Signup successful!" : "❌ Signup failed!");
        } else if (choice.equals("2")) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            User user = AuthService.login(username, password);
            if (user != null && user.getRole().equalsIgnoreCase("admin")) {
                adminMenu();
            } else {
                System.out.println("❌ Invalid credentials or not an admin.");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Flight");
            System.out.println("2. View Flights");
            System.out.println("3. Update Flight");
            System.out.println("4. Delete Flight");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    AdminService.addFlight();
                    break;
                case "2":
                    AdminService.viewFlights();
                    break;
                case "3":
                    AdminService.updateFlight();
                    break;
                case "4":
                    AdminService.deleteFlight();
                    break;
                case "5":
                    AdminService.cancelBooking();
                    break;
                case "6":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void handlePassenger() {
        System.out.println("\n--- Passenger Portal ---");
        System.out.println("1. Signup");
        System.out.println("2. Login");
        System.out.print("Choice: ");
        String choice = sc.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            boolean success = AuthService.signup(username, password, "passenger");
            System.out.println(success ? "✅ Signup successful!" : "❌ Signup failed!");
        } else if (choice.equals("2")) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            User user = AuthService.login(username, password);
            if (user != null && user.getRole().equalsIgnoreCase("passenger")) {
                passengerMenu(user);
            } else {
                System.out.println("❌ Invalid credentials or not a passenger.");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private static void passengerMenu(User user) {
        while (true) {
            System.out.println("\n--- Passenger Menu ---");
            System.out.println("1. Book Flight");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();1

            switch (choice) {
                case "1":
                    BookingService.bookFlight(user.getUserId());
                    break;
                case "2":
                    BookingService.viewBookings(user.getUserId());
                    break;
                case "3":
                    BookingService.cancelBooking(user.getUserId());
                    break;
                case "4":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }
}
