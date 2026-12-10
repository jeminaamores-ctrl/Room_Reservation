import java.util.Scanner;

public class ReservationApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Preloaded Rooms
        Room[] rooms = {
            new StandardRoom(101, "Standard", 2, 1000.00, "Vacant"),
            new StandardRoom(102, "Standard", 4, 1000.00, "Vacant"),
            new StandardRoom(103, "Standard", 5, 1000.00, "Vacant"),

            new DeluxeRoom(201, "Deluxe", 2, 1500.00, "Vacant"),
            new DeluxeRoom(202, "Deluxe", 4, 1500.00, "Vacant"),
            new DeluxeRoom(203, "Deluxe", 5, 1500.00, "Vacant")
        };

        int choice;

        do {
            System.out.println("\n===== ROOM RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Reserve Room");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // VIEW ROOMS
                case 1:
                    System.out.println("\n===== AVAILABLE ROOMS =====");

                    for (Room r : rooms) {
                        System.out.println("\nRoom Number: " + r.getRoomNumber());
                        System.out.println("Room Type: " + r.getRoomType());
                        System.out.println("Capacity: " + r.getCapacity());
                        System.out.println("Rate per Night: " + r.getNightlyRate());
                        System.out.println("Status: " + r.getStatus());
                    }
                    break;

                // RESERVE ROOM
                case 2:
                    System.out.print("\nEnter Room Number: ");
                    int roomNumber = input.nextInt();
                    input.nextLine();

                    Room selectedRoom = null;

                    // Find selected room
                    for (Room r : rooms) {
                        if (r.getRoomNumber() == roomNumber) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    // Validate room number
                    if (selectedRoom == null) {
                        System.out.println("Room not found.");
                        break;
                    }

                    // Validate room status
                    if (selectedRoom.getStatus().equals("Reserved")) {
                        System.out.println("This room is already reserved.");
                        break;
                    }

                    // Guest Information
                    System.out.print("Enter Guest Name: ");
                    String guestName = input.nextLine();

                    // Validate guest name
                    if (guestName.trim().isEmpty()) {
                        System.out.println("Guest name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Number of Guests: ");
                    int guests = input.nextInt();

                    // Validate guest count
                    if (guests <= 0 || guests > selectedRoom.getCapacity()) {
                        System.out.println("Invalid number of guests.");
                        break;
                    }

                    System.out.print("Enter Number of Nights: ");
                    int nights = input.nextInt();
                    input.nextLine();

                    // Validate number of nights
                    if (nights <= 0) {
                        System.out.println("Number of nights must be at least 1.");
                        break;
                    }

                    // Display Guest Information
                    System.out.println("\n===== GUEST INFORMATION =====");
                    System.out.println("Guest Name: " + guestName);
                    System.out.println("Number of Guests: " + guests);
                    System.out.println("Number of Nights: " + nights);

                    // Basic Reservation
                    selectedRoom.setGuestName(guestName);

                    Reservable reservation = selectedRoom;
                    reservation.reserve();

                    // Calculate total cost
                    double totalCost = selectedRoom.computeCost(nights);

                    // Reservation summary
                    System.out.println("\n===== RESERVATION SUMMARY =====");
                    System.out.println("Guest Name: " + guestName);
                    System.out.println("Room Number: " + selectedRoom.getRoomNumber());
                    System.out.println("Room Type: " + selectedRoom.getRoomType());
                    System.out.println("Number of Guests: " + guests);
                    System.out.println("Number of Nights: " + nights);
                    System.out.printf("Total Cost: %.2f%n", totalCost);
                    System.out.println("Status: " + selectedRoom.getStatus());
                    System.out.println("Reservation successful!");

                    break;

                // EXIT
                case 3:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose 1 to 3.");
            }

        } while (choice != 3);

        input.close();
    }
}