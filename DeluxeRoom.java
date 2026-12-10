public class DeluxeRoom extends Room {

    public DeluxeRoom(int roomNumber, String roomType, int capacity,
                      double nightlyRate, String status) {

        super(roomNumber, roomType, capacity, nightlyRate, status);
    }

    @Override
    public double computeCost(int nights) {
        return (getNightlyRate() * nights) + 200;
    }
}