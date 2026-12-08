public class DeluxeRoom extends Room {

    public DeluxeRoom(int roomNumber, String roomType, int capacity,
                      double nightlyRate, String status, String guestName) {

        super(roomNumber, roomType, capacity, nightlyRate, status, guestName);
    }

    @Override
    public double computeCost(int nights) {
        return (getNightlyRate() + 200) * nights;
    }
}