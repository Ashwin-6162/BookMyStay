public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        System.out.println("Add-on Service Selection");

        // Example reservation
        String reservationId = "Single-1";

        // Add-on services (example)
        double foodService = 1000.0;
        double laundryService = 500.0;

        double totalAddOnCost = foodService + laundryService;

        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Total Add-On Cost: " + totalAddOnCost);
    }
}