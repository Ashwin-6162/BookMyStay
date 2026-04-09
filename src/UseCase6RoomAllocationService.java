public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("Room Allocation Processing");

        BookingRequestQueue queue = new BookingRequestQueue();
        RoomAllocationService service = new RoomAllocationService();

        // Same requests as UC5
        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("Subha", "Single"));
        queue.addRequest(new Reservation("Vanmathi", "Suite"));

        while (queue.hasPendingRequests()) {

            Reservation r = queue.processRequest();

            String roomId = service.allocateRoom(r.roomType);

            if (roomId != null) {
                System.out.println("Booking confirmed for Guest: "
                        + r.guestName + ", Room ID: " + roomId);
            } else {
                System.out.println("No rooms available for " + r.roomType);
            }
        }
    }
}