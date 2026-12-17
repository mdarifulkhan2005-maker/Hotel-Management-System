package model;

// Abstract parent class: common details shared by every room.
public abstract class Room {
    private String roomId;
    private String roomType;
    private double pricePerNight;
    private String status;

    public Room(String roomId, String roomType, double pricePerNight, String status) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    public String getRoomId() { return roomId; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public String getStatus() { return status; }

    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
    public void setStatus(String status) { this.status = status; }

    // Each child class provides its own description.
    public abstract String getRoomDescription();
}
