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
        public boolean equals(Object obj) {
            if (!(obj instanceof Bogie)) return false;
            return id.equals(((Bogie) obj).id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }

    public static void main(String[] args) {

        // Create large dataset (for fair comparison)
        List<Bogie> bogies = new ArrayList<>();
        Map<String, Integer> capacityMap = new HashMap<>();

        for (int i = 1; i <= 100000; i++) {
            String id = "B" + i;
            bogies.add(new Bogie(id, "Sleeper"));
            capacityMap.put(id, i % 100);
        }

        // =========================
        // LOOP APPROACH
        // =========================
        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (capacityMap.get(b.id) >= 50) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();

        // =========================
        // STREAM APPROACH
        // =========================
        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> capacityMap.get(b.id) >= 50)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();

        // =========================
        // RESULTS
        // =========================
        System.out.println("Loop Time (ns): " + (endLoop - startLoop));
        System.out.println("Stream Time (ns): " + (endStream - startStream));
    }

    // 🔹 Regex (UC11)
    public static boolean validateTrainId(String id) {
        return Pattern.matches("TRN-\\d{4}", id);
    }

    public static boolean validateCargoCode(String code) {
        return Pattern.matches("CG-\\d{4}", code);
    }
}