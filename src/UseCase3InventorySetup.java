
    public class UseCase3InventorySetup {

        public static void main(String[] args) {

            int singleBeds = 1;
            int singleSize = 250;
            double singlePrice = 1500.0;
            int singleAvailable = 5;

            int doubleBeds = 2;
            int doubleSize = 400;
            double doublePrice = 2500.0;
            int doubleAvailable = 3;

            int suiteBeds = 3;
            int suiteSize = 750;
            double suitePrice = 5000.0;
            int suiteAvailable = 2;

            System.out.println("Hotel Room Inventory Status\n");

            System.out.println("Single Room:");
            System.out.println("Beds: " + singleBeds);
            System.out.println("Size: " + singleSize + " sqft");
            System.out.println("Price per night: " + singlePrice);
            System.out.println("Available Rooms: " + singleAvailable);

            System.out.println();

            System.out.println("Double Room:");
            System.out.println("Beds: " + doubleBeds);
            System.out.println("Size: " + doubleSize + " sqft");
            System.out.println("Price per night: " + doublePrice);
            System.out.println("Available Rooms: " + doubleAvailable);

            System.out.println();

            System.out.println("Suite Room:");
            System.out.println("Beds: " + suiteBeds);
            System.out.println("Size: " + suiteSize + " sqft");
            System.out.println("Price per night: " + suitePrice);
            System.out.println("Available Rooms: " + suiteAvailable);
        }
    }

