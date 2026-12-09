public class StandardRoom extends Room {

    public StandardRoom(int roomNumber, String roomType, int capacity,
    double nightlyRate, String status) {
    super(roomNumber, roomType, capacity, nightlyRate, status);
    }

    @Override
    public double computeCost(int nights) {
        return getNightlyRate() * nights;
    }
}