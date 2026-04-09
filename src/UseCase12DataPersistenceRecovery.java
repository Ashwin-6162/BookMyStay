import java.io.*;
import java.util.HashMap;

public class UseCase12DataPersistenceRecovery {

    static final String FILE_NAME = "inventory.txt";

    public static void main(String[] args) {

        HashMap<String, Integer> inventory = new HashMap<>();

        System.out.println("System Recovery");

        File file = new File(FILE_NAME);

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {

                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(":");
                    inventory.put(parts[0], Integer.parseInt(parts[1]));
                }

                System.out.println("Inventory loaded from file.");

            } catch (Exception e) {
                System.out.println("Error reading file.");
            }

        } else {
            System.out.println("No valid inventory data found. Starting fresh.");

            inventory.put("Single", 5);
            inventory.put("Double", 3);
            inventory.put("Suite", 2);
        }

        System.out.println("\nCurrent Inventory:");
        System.out.println("Single: " + inventory.get("Single"));
        System.out.println("Double: " + inventory.get("Double"));
        System.out.println("Suite: " + inventory.get("Suite"));

        // Save inventory
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (String key : inventory.keySet()) {
                bw.write(key + ":" + inventory.get(key));
                bw.newLine();
            }

            System.out.println("\nInventory saved successfully.");

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }
}