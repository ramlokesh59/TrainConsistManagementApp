import java.util.*;
import java.util.stream.Collectors;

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

        // Reuse list (can include duplicates for grouping test)
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 70));   // duplicate type
        bogies.add(new Bogie("AC Chair", 60));  // duplicate type

        // 🔷 Grouping by bogie type (name)
        Map<String, List<Bogie>> groupedBogies =
                bogies.stream()
                        .collect(Collectors.groupingBy(b -> b.name));

        // Display grouped result
        System.out.println("Grouped Bogies:\n");

        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println("Type: " + entry.getKey());

            for (Bogie b : entry.getValue()) {
                System.out.println("   Capacity: " + b.capacity);
            }
        }

        // Verify original list unchanged
        System.out.println("\nOriginal List (Unchanged):");
        for (Bogie b : bogies) {
            b.display();
        }
    }
}