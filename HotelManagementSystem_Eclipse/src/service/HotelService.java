package service;

import java.util.ArrayList;
import model.Room;
import model.StandardRoom;
import model.DeluxeRoom;
import model.SuiteRoom;

public class HotelService {
    private final ArrayList<Room> rooms = new ArrayList<>();

    public HotelService() {
        // Sample data makes the table useful when the program first opens.
        addRoom(new StandardRoom("R101", 1000, "Available"));
        addRoom(new StandardRoom("R102", 1000, "Occupied"));
        addRoom(new DeluxeRoom("R103", 1500, "Available"));
        addRoom(new SuiteRoom("R105", 2500, "Available"));
    }

    public boolean addRoom(Room room) {
        if (searchRoom(room.getRoomId()) != null) return false;
        rooms.add(room);
        return true;
    }

    public ArrayList<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public Room searchRoom(String id) {
        for (Room room : rooms) {
            if (room.getRoomId().equalsIgnoreCase(id.trim())) return room;
        }
        return null;
    }

    public boolean updateRoom(String id, String type, double price, String status) {
        Room room = searchRoom(id);
        if (room == null) return false;
        room.setRoomType(type);
        room.setPricePerNight(price);
        room.setStatus(status);
        return true;
    }

    public boolean deleteRoom(String id) {
        Room room = searchRoom(id);
        return room != null && rooms.remove(room);
    }

    // Demonstrates polymorphism: each room object returns its own description.
    public String getRoomDescription(String id) {
        Room room = searchRoom(id);
        return room == null ? "Room not found." : room.getRoomDescription();
    }

    public Room createRoom(String id, String type, double price, String status) {
        switch (type) {
            case "Standard": return new StandardRoom(id, price, status);
            case "Deluxe": return new DeluxeRoom(id, price, status);
            default: return new SuiteRoom(id, price, status);
        }
    }
}
