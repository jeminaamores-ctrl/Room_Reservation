public abstract class Room implements Reservable{
    private int roomNumber;
    private String roomType;
    private int capacity;
    private double nightlyRate;
    private String status;
    private String guestName;
    int fee = 200;

    public Room(int roomNumber, String roomType, int capacity, double nightlyRate, String status, String guestName){
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.nightlyRate =nightlyRate;
        this.status = status;
        this.guestName =guestName;
    }

    public void setRoomNumber(int roomNumber){
        this.roomNumber = roomNumber;
    }
    public int getRoomNumber(){
        return roomNumber;
    }
    public void setRoomType(String roomType){
        this.roomType =roomType;
    }
    public String getRoomType(){
        return roomType;
    }
    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
    public int getCapacity(){
        return capacity;
    }
    public void setNightlyRate(double nightlyRate){
        this.nightlyRate = nightlyRate;
    }
    public double getNightlyRate(){
        return nightlyRate;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public String getStatus(){
        return status;
    }
    public void setGuestName(String guestName){
        this.guestName = guestName;
    }
    public String getGuestName(){
        return guestName;
    }
    public abstract double computeCost(int nights);

    public String Description(){
        System.out.println("Breakfast");
    }

    @Override
    public void reserve(){
       this.status = "Reserved";
    }
    
    @Override
    public void checkOut(){
       this.status = "Vacant";
       this.guestName = "";
    }
    
}