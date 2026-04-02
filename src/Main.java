import java.util.ArrayList;
import java.util.List;

class TrainManagementApp {

    // 🔹 Bogie Class
    static class Bogie {
        String id;
        String type;
        int capacity;

        public Bogie(String id, String type, int capacity) {
            this.id = id;
            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return "Bogie ID: " + id + ", Type: " + type + ", Capacity: " + capacity;
        }
    }

    public static void main(String[] args) {

        // =========================
        // UC1: Initialize Train
        // =========================
        List<Bogie> trainConsist = new ArrayList<>();

        System.out.println("=== UC1: Train Initialized ===");
        displayTrain(trainConsist);

        // =========================
        // UC2: Add Bogies
        // =========================
        System.out.println("\n=== UC2: Adding Bogies ===");

        trainConsist.add(new Bogie("B1", "Sleeper", 72));
        trainConsist.add(new Bogie("B2", "AC Chair", 60));
        trainConsist.add(new Bogie("B3", "First Class", 40));

        displayTrain(trainConsist);

        // Remove a bogie
        System.out.println("\nRemoving Bogie B2...");
        trainConsist.removeIf(b -> b.id.equals("B2"));

        displayTrain(trainConsist);

        // Check if bogie exists
        System.out.println("\nChecking if B1 exists...");
        boolean exists = trainConsist.stream()
                .anyMatch(b -> b.id.equals("B1"));

        System.out.println("B1 exists? " + exists);
    }

    // 🔹 Display Method
    public static void displayTrain(List<Bogie> trainConsist) {
        if (trainConsist.isEmpty()) {
            System.out.println("Train is empty.");
            return;
        }

        System.out.println("Total bogies: " + trainConsist.size());

        for (int i = 0; i < trainConsist.size(); i++) {
            System.out.println((i + 1) + ". " + trainConsist.get(i));
        }
    }
}