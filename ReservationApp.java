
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
            System.out.print("Enter your choice: ");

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
                    if (selectedRoom.getStatus().equalsIgnoreCase("Reserved")) {
                        System.out.println("This room is already reserved.");
                        break;
                    }

                    System.out.println("\nSelected Room: "
                            + selectedRoom.getRoomNumber());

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
                    if (guests <= 0) {
                        System.out.println("Number of guests must be greater than zero.");
                        break;
                    }

                    if (guests > selectedRoom.getCapacity()) {
                        System.out.println("Guest count exceeds room capacity.");
                        break;
                    }

                    System.out.print("Enter Number of Nights: ");
                    int nights = input.nextInt();
                    input.nextLine();

                    // Validate number of nights
                    if (nights <= 0) {
                        System.out.println("Number of nights must be greater than zero.");
                        break;
                    }

                    // Display Guest Information
                    System.out.println("\n===== GUEST INFORMATION =====");
                    System.out.println("Guest: " + guestName);
                    System.out.println("Guests: " + guests);
                    System.out.println("Nights: " + nights);

                    // Basic Reservation
                    selectedRoom.setGuestName(guestName);

                    Reservable reservation = selectedRoom;
                    reservation.reserve();

                    System.out.println("\nReservation successful!");
                    System.out.println("Room Number: "
                            + selectedRoom.getRoomNumber());
                    System.out.println("Guest Name: " + guestName);
                    System.out.println("Room Status: "
                            + selectedRoom.getStatus());

                    break;

                // EXIT
                case 3:
                    System.out.println("\nThank you for using the system!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 3);

        input.close();
    }
}
