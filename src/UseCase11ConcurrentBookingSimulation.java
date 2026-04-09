public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        System.out.println("Concurrent Booking Simulation");

        ConcurrentBookingService service = new ConcurrentBookingService();

        Thread t1 = new Thread(() -> {
            System.out.println(service.bookRoom("Abhi", "Single"));
            System.out.println(service.bookRoom("Vanmathi", "Double"));
        });

        Thread t2 = new Thread(() -> {
            System.out.println(service.bookRoom("Kural", "Suite"));
            System.out.println(service.bookRoom("Subha", "Single"));
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread execution interrupted.");
        }

        service.printInventory();
    }
}