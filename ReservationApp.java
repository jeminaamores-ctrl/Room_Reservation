public ReservationApp{
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);

     // Preloaded rooms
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
            case 1:
                    System.out.println("\n===== AVAILABLE ROOMS =====");

                    for (Room r : rooms) {
                        System.out.println("\nRoom Number: " + r.getRoomNumber());
                        System.out.println("Room Type: " + r.getRoomType());
                        System.out.println("Capacity: " + r.getCapacity());
                        System.out.println("Rate: " + r.getNightlyRate());
                        System.out.println("Status: " + r.getStatus());
                    }
                    break;

                case 2:
                    System.out.print("\nEnter Room Number: ");
                    int roomNumber = input.nextInt();

                    Room selectedRoom = null;

                    for (Room r : rooms) {
                        if (r.getRoomNumber() == roomNumber) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room not found.");
                    } else {
                        System.out.println("Selected Room: " +
                                           selectedRoom.getRoomNumber());
                    }
                    break;
                    if (selectedRoom == null) {
                        System.out.println("Room not found.");
                        break;
                    }

                    System.out.print("Enter Guest Name: ");
                    String guestName = input.nextLine();

                    System.out.print("Enter Number of Guests: ");
                    int guests = input.nextInt();

                    System.out.print("Enter Number of Nights: ");
                    int nights = input.nextInt();

                    System.out.println("\nGuest Information Added!");
                    System.out.println("Guest: " + guestName);
                    System.out.println("Guests: " + guests);
                    System.out.println("Nights: " + nights);

                    break;


                case 3:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            

        }  while(choice != 3)  

        input.close();

        

    }

}