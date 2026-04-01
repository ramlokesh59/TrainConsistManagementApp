import java.util.*;
import java.util.stream.*;

// Bogie class
class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    void display() {
        System.out.println(name + " - Capacity: " + capacity);
    }
}

public class Main {
    public static void main(String[] args) {

        // Reuse list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 70));

        // 🔷 Step 1: Convert to stream
        // 🔷 Step 2: Extract capacity
        // 🔷 Step 3: Sum using reduce

        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)        // extract capacity
                .reduce(0, Integer::sum);   // aggregate

        // Display result
        System.out.println("Total Seating Capacity: " + totalCapacity);

        // Verify original list unchanged
        System.out.println("\nOriginal List (Unchanged):");
        for (Bogie b : bogies) {
            b.display();
        }
    }
}