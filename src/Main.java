import java.util.*;
import java.util.regex.*;
import java.util.stream.Collectors;
 class TrainManagementApp {

    // 🔹 Passenger/Genuine Bogie
    static class Bogie {
        String id;
        String type;

        public Bogie(String id, String type) {
            this.id = id;
            this.type = type;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Bogie)) return false;
            return id.equals(((Bogie) obj).id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }

    // 🔹 Goods Bogie (UC12)
    static class GoodsBogie {
        String id;
        String shape;   // Cylindrical / Rectangular
        String cargo;

        public GoodsBogie(String id, String shape, String cargo) {
            this.id = id;
            this.shape = shape;
            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return id + " | " + shape + " | " + cargo;
        }
    }

    public static void main(String[] args) {

        // =========================
        // UC1 → UC11 (short setup)
        // =========================
        LinkedHashSet<Bogie> trainConsist = new LinkedHashSet<>();
        Map<String, Integer> capacityMap = new HashMap<>();

        addBogie(trainConsist, capacityMap, "B101", "Sleeper", 72);
        addBogie(trainConsist, capacityMap, "B102", "AC Chair", 60);
        addBogie(trainConsist, capacityMap, "B103", "First Class", 40);

        // =========================
        // UC12: SAFETY CHECK
        // =========================
        System.out.println("\n=== UC12: Safety Check ===");

        List<GoodsBogie> goods = Arrays.asList(
                new GoodsBogie("G1", "Cylindrical", "Petrol"),
                new GoodsBogie("G2", "Rectangular", "Coal"),
                new GoodsBogie("G3", "Cylindrical", "Coal") // ❌ invalid
        );

        // Rule: Cylindrical → only liquid cargo
        boolean allSafe = goods.stream().allMatch(g ->
                !(g.shape.equals("Cylindrical") && !isLiquid(g.cargo))
        );

        // Display all bogies
        goods.forEach(System.out::println);

        // Result
        System.out.println("\nAll goods safe? " + allSafe);
    }

    // 🔹 Add bogie
    public static void addBogie(Set<Bogie> set, Map<String, Integer> map,
                                String id, String type, int capacity) {

        Bogie b = new Bogie(id, type);

        if (set.contains(b)) return;

        set.add(b);
        map.put(id, capacity);
    }

    // 🔹 Helper: check liquid cargo
    public static boolean isLiquid(String cargo) {
        return cargo.equalsIgnoreCase("Petrol") ||
                cargo.equalsIgnoreCase("Oil") ||
                cargo.equalsIgnoreCase("Diesel");
    }

    // 🔹 Regex validation (UC11)
    public static boolean validateTrainId(String id) {
        return Pattern.matches("TRN-\\d{4}", id);
    }

    public static boolean validateCargoCode(String code) {
        return Pattern.matches("CG-\\d{4}", code);
    }
}