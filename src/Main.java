import java.util.*;
import java.util.regex.*;
import java.util.stream.Collectors;

 class TrainManagementApp {

    // 🔹 Custom Exception (UC14)
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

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

    // 🔹 Passenger Bogie with validation
    static class PassengerBogie extends Bogie {
        int capacity;

        public PassengerBogie(String id, String type, int capacity)
                throws InvalidCapacityException {

            super(id, type);

            if (capacity <= 0) {
                throw new InvalidCapacityException(
                        "Invalid capacity for bogie " + id + ": " + capacity);
            }

            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        List<PassengerBogie> bogies = new ArrayList<>();

        try {
            bogies.add(new PassengerBogie("B101", "Sleeper", 72));
            bogies.add(new PassengerBogie("B102", "AC Chair", 60));

            // ❌ Invalid
            bogies.add(new PassengerBogie("B103", "First Class", -10));

        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Display valid bogies
        System.out.println("\nValid Bogies:");
        for (PassengerBogie b : bogies) {
            System.out.println(b.id + " | " + b.type + " | Capacity: " + b.capacity);
        }
    }

    // 🔹 Regex (UC11)
    public static boolean validateTrainId(String id) {
        return Pattern.matches("TRN-\\d{4}", id);
    }

    public static boolean validateCargoCode(String code) {
        return Pattern.matches("CG-\\d{4}", code);
    }
}