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
                    System.out.println("Reservation feature coming soon.");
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