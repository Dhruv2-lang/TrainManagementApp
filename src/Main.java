import java.util.*;

 class TrainManagementApp {

    // 🔹 Custom Exception
    static class UnsafeCargoException extends Exception {
        public UnsafeCargoException(String message) {
            super(message);
        }
    }

    // 🔹 Goods Bogie
    static class GoodsBogie {
        String id;
        String shape; // Cylindrical / Rectangular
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

        System.out.println("=== UC15: Safe Cargo Assignment ===");

        List<GoodsBogie> goodsList = Arrays.asList(
                new GoodsBogie("G1", "Rectangular", "Petrol"), // ❌ unsafe
                new GoodsBogie("G2", "Cylindrical", "Petrol"), // ✅ safe
                new GoodsBogie("G3", "Rectangular", "Coal")    // ✅ safe
        );

        for (GoodsBogie g : goodsList) {
            try {
                assignCargo(g);
                System.out.println("✅ Assigned: " + g);
            } catch (UnsafeCargoException e) {
                System.out.println("❌ Error: " + e.getMessage());
            } finally {
                System.out.println("✔ Checked bogie: " + g.id);
            }
        }
    }

    // 🔹 Safety Rule
    public static void assignCargo(GoodsBogie g) throws UnsafeCargoException {

        // Rule:
        // Rectangular → NOT for liquids
        if (g.shape.equalsIgnoreCase("Rectangular") &&
                isLiquid(g.cargo)) {

            throw new UnsafeCargoException(
                    "Unsafe: " + g.cargo + " cannot go in " + g.shape + " bogie"
            );
        }
    }

    // 🔹 Helper
    public static boolean isLiquid(String cargo) {
        return cargo.equalsIgnoreCase("Petrol") ||
                cargo.equalsIgnoreCase("Oil") ||
                cargo.equalsIgnoreCase("Diesel");
    }
}