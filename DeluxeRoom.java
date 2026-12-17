package model;

public class DeluxeRoom extends Room {
    public DeluxeRoom(String id, double price, String status) {
        super(id, "Deluxe", price, status);
    }

    @Override
    public String getRoomDescription() {
        return "A spacious room with extra comfort and amenities.";
    }
}
