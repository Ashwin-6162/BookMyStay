import java.util.HashMap;

public class ConcurrentBookingService {

    HashMap<String, Integer> inventory = new HashMap<>();

    public ConcurrentBookingService() {
        inventory.put("Single", 5);
        inventory.put("Double", 3);
        inventory.put("Suite", 2);
    }

    // synchronized → prevents conflicts
    public synchronized String bookRoom(String guest, String roomType) {

        int available = inventory.get(roomType);

        if (available > 0) {
            int roomNumber = available;
            inventory.put(roomType, available - 1);

            return "Booking confirmed for Guest: " + guest +
                    ", Room ID: " + roomType + "-" + roomNumber;
        } else {
            return "No rooms available for " + guest;
        }
    }

    public void printInventory() {
        System.out.println("\nRemaining Inventory:");
        System.out.println("Single: " + inventory.get("Single"));
        System.out.println("Double: " + inventory.get("Double"));
        System.out.println("Suite: " + inventory.get("Suite"));
    }
}