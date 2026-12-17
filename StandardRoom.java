package model;

public class StandardRoom extends Room {
    public StandardRoom(String id, double price, String status) {
        super(id, "Standard", price, status);
    }

    @Override
    public String getRoomDescription() {
        return "A comfortable room for a simple and relaxing stay.";
    }
}
