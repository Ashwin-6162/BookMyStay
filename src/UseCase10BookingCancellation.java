public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("Booking Cancellation");

        // Example data
        String roomType = "Single";
        String reservationId = "Single-1";

        int currentAvailability = 5;

        // Cancel booking → increase availability
        currentAvailability++;

        System.out.println("Booking cancelled successfully. Inventory restored for room type: " + roomType);

        System.out.println();
        System.out.println("Rollback History (Most Recent First):");
        System.out.println("Released Reservation ID: " + reservationId);

        System.out.println();
        System.out.println("Updated Single Room Availability: " + currentAvailability);
    }
}