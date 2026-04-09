import java.util.HashMap;

public class RoomAllocationService {

    HashMap<String, Integer> roomAvailability = new HashMap<>();

    public RoomAllocationService() {
        roomAvailability.put("Single", 2);
        roomAvailability.put("Double", 1);
        roomAvailability.put("Suite", 1);
    }

    public String allocateRoom(String roomType) {

        int available = roomAvailability.get(roomType);

        if (available > 0) {
            int roomNumber = available;
            roomAvailability.put(roomType, available - 1);
            return roomType + "-" + roomNumber;
        } else {
            return null;
        }
    }
}