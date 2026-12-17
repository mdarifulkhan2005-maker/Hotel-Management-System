package model;

public class SuiteRoom extends Room {
    public SuiteRoom(String id, double price, String status) {
        super(id, "Suite", price, status);
    }

    @Override
    public String getRoomDescription() {
        return "A premium room with a separate sitting area and extra space.";
    }
}
