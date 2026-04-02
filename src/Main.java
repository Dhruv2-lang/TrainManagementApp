import java.util.*;
import java.util.stream.Collectors;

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

        // Add bogies
        addBogie(trainConsist, capacityMap, "B101", "Sleeper", 72);
        addBogie(trainConsist, capacityMap, "B102", "AC Chair", 60);
        addBogie(trainConsist, capacityMap, "B103", "First Class", 40);
        addBogie(trainConsist, capacityMap, "B104", "Sleeper", 30);

        // =========================
        // UC7: SORT
        // =========================
        System.out.println("\n=== Sorted by Capacity ===");

        List<Bogie> sortedList = new ArrayList<>(trainConsist);
        sortedList.sort((b1, b2) ->
                capacityMap.get(b2.id) - capacityMap.get(b1.id)
        );

        sortedList.forEach(b ->
                System.out.println(b + ", Capacity: " + capacityMap.get(b.id))
        );

        // =========================
        // UC8: FILTER
        // =========================
        System.out.println("\n=== Filter: Capacity >= 50 ===");

        List<Bogie> filtered = trainConsist.stream()
                .filter(b -> capacityMap.get(b.id) >= 50)
                .collect(Collectors.toList());

        filtered.forEach(b ->
                System.out.println(b + ", Capacity: " + capacityMap.get(b.id))
        );

        // =========================
        // UC10: REDUCE (TOTAL SEATS)
        // =========================
        System.out.println("\n=== Total Seat Capacity ===");

        int totalSeats = trainConsist.stream()
                .map(b -> capacityMap.get(b.id))
                .reduce(0, Integer::sum);

        System.out.println("Total Seats in Train: " + totalSeats);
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
}