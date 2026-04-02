import java.util.*;

 class TrainManagementApp {

    // 🔹 Bogie Class
    static class Bogie {
        String id;
        String type;

        public Bogie(String id, String type) {
            this.id = id;
            this.type = type;
        }

        @Override
        public String toString() {
            return "Bogie ID: " + id + ", Type: " + type;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Bogie)) return false;
            Bogie b = (Bogie) obj;
            return id.equals(b.id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }

    public static void main(String[] args) {

        // UC1 → UC5
        LinkedHashSet<Bogie> trainConsist = new LinkedHashSet<>();

        // UC6
        Map<String, Integer> capacityMap = new HashMap<>();

        System.out.println("=== Train Initialized ===");
        displayTrain(trainConsist);

        // Add bogies
        addBogie(trainConsist, capacityMap, "B101", "Sleeper", 72);
        addBogie(trainConsist, capacityMap, "B102", "AC Chair", 60);
        addBogie(trainConsist, capacityMap, "B103", "First Class", 40);

        // Duplicate
        addBogie(trainConsist, capacityMap, "B101", "Sleeper", 72);

        displayTrain(trainConsist);

        // Remove last (UC5)
        System.out.println("\nRemoving last bogie...");
        removeLastBogie(trainConsist, capacityMap);

        displayTrain(trainConsist);

        // UC6: Show map
        System.out.println("\n=== Capacity Map ===");
        for (String id : capacityMap.keySet()) {
            System.out.println(id + " → " + capacityMap.get(id));
        }

        // =========================
        // UC7: SORT BY CAPACITY
        // =========================
        System.out.println("\n=== Sorted Bogies by Capacity ===");

        List<Bogie> sortedList = new ArrayList<>(trainConsist);

        // Custom Comparator
        sortedList.sort((b1, b2) ->
                capacityMap.get(b2.id) - capacityMap.get(b1.id) // DESC order
        );

        for (Bogie b : sortedList) {
            System.out.println(b + ", Capacity: " + capacityMap.get(b.id));
        }
    }

    // 🔹 Add bogie
    public static void addBogie(Set<Bogie> set, Map<String, Integer> map,
                                String id, String type, int capacity) {

        Bogie bogie = new Bogie(id, type);

        if (set.contains(bogie)) {
            System.out.println("Duplicate ignored: " + id);
            return;
        }

        set.add(bogie);
        map.put(id, capacity);

        System.out.println("Added: " + bogie + ", Capacity: " + capacity);
    }

    // 🔹 Remove last bogie
    public static void removeLastBogie(LinkedHashSet<Bogie> set,
                                       Map<String, Integer> map) {

        if (set.isEmpty()) return;

        Bogie last = null;
        for (Bogie b : set) {
            last = b;
        }

        if (last != null) {
            set.remove(last);
            map.remove(last.id);
            System.out.println("Removed: " + last);
        }
    }

    // 🔹 Display train
    public static void displayTrain(Set<Bogie> trainConsist) {
        if (trainConsist.isEmpty()) {
            System.out.println("Train is empty.");
            return;
        }

        System.out.println("Total bogies: " + trainConsist.size());

        int i = 1;
        for (Bogie b : trainConsist) {
            System.out.println(i++ + ". " + b);
        }
    }
}