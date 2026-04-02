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
        // UC9: GROUP BY TYPE
        // =========================
        System.out.println("\n=== Grouped Bogies by Type ===");

        Map<String, List<Bogie>> grouped = trainConsist.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        for (String type : grouped.keySet()) {
            System.out.println("\n" + type + ":");
            for (Bogie b : grouped.get(type)) {
                System.out.println("  " + b + ", Capacity: " + capacityMap.get(b.id));
            }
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
    }
}