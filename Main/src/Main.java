import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Create HashMap to store bogie → capacity
        HashMap<String, Integer> bogieCapacity = new HashMap<>();

        // Insert bogie-capacity mappings
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 54);
        bogieCapacity.put("First Class", 24);
        bogieCapacity.put("Cargo", 100); // load capacity (example)

        // Display bogie capacities
        System.out.println("Bogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}