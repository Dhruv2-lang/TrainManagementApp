import java.util.*;
import java.util.regex.*;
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

        // =========================
        // UC1 → UC9
        // =========================
        LinkedHashSet<Bogie> trainConsist = new LinkedHashSet<>();
        Map<String, Integer> capacityMap = new HashMap<>();

        addBogie(trainConsist, capacityMap, "B101", "Sleeper", 72);
        addBogie(trainConsist, capacityMap, "B102", "AC Chair", 60);
        addBogie(trainConsist, capacityMap, "B103", "First Class", 40);
        addBogie(trainConsist, capacityMap, "B104", "Sleeper", 30);

        // =========================
        // UC7: SORT
        // =========================
        List<Bogie> sorted = new ArrayList<>(trainConsist);
        sorted.sort((a, b) -> capacityMap.get(b.id) - capacityMap.get(a.id));

        // =========================
        // UC8: FILTER
        // =========================
        List<Bogie> filtered = trainConsist.stream()
                .filter(b -> capacityMap.get(b.id) >= 50)
                .collect(Collectors.toList());

        // =========================
        // UC9: GROUP
        // =========================
        Map<String, List<Bogie>> grouped = trainConsist.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        // =========================
        // UC11: VALIDATION (REGEX)
        // =========================
        System.out.println("\n=== UC11: Validation ===");

        String trainId = "TRN-1234";
        String invalidTrainId = "TRN123";

        System.out.println("Train ID " + trainId + " valid? " + validateTrainId(trainId));
        System.out.println("Train ID " + invalidTrainId + " valid? " + validateTrainId(invalidTrainId));

        String cargoCode = "CG-5678";
        String invalidCargo = "C567";

        System.out.println("Cargo Code " + cargoCode + " valid? " + validateCargoCode(cargoCode));
        System.out.println("Cargo Code " + invalidCargo + " valid? " + validateCargoCode(invalidCargo));
    }

    // 🔹 Add bogie
    public static void addBogie(Set<Bogie> set, Map<String, Integer> map,
                                String id, String type, int capacity) {

        Bogie bogie = new Bogie(id, type);

        if (set.contains(bogie)) return;

        set.add(bogie);
        map.put(id, capacity);
    }

    // 🔹 Regex validation for Train ID (TRN-1234)
    public static boolean validateTrainId(String id) {
        Pattern pattern = Pattern.compile("TRN-\\d{4}");
        Matcher matcher = pattern.matcher(id);
        return matcher.matches();
    }

    // 🔹 Regex validation for Cargo Code (CG-1234)
    public static boolean validateCargoCode(String code) {
        Pattern pattern = Pattern.compile("CG-\\d{4}");
        Matcher matcher = pattern.matcher(code);
        return matcher.matches();
    }
}