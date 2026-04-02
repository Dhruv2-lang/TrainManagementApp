import java.util.*;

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
        Set<String> bogieIds = new HashSet<>(); // UC3

        System.out.println("=== UC1: Train Initialized ===");
        displayTrain(trainConsist);

        // =========================
        // UC2 + UC3: Add Bogies with UNIQUE IDs
        // =========================
        System.out.println("\n=== UC2 + UC3: Adding Bogies ===");

        addBogie(trainConsist, bogieIds, new Bogie("B101", "Sleeper", 72));
        addBogie(trainConsist, bogieIds, new Bogie("B102", "AC Chair", 60));
        addBogie(trainConsist, bogieIds, new Bogie("B103", "First Class", 40));

        // Duplicate (will be ignored)
        addBogie(trainConsist, bogieIds, new Bogie("B101", "Sleeper", 72));

        displayTrain(trainConsist);

        // =========================
        // Remove bogie
        // =========================
        System.out.println("\nRemoving Bogie B102...");
        removeBogie(trainConsist, bogieIds, "B102");

        displayTrain(trainConsist);

        // =========================
        // Check existence
        // =========================
        System.out.println("\nChecking if B101 exists...");
        boolean exists = bogieIds.contains("B101");
        System.out.println("B101 exists? " + exists);

        // =========================
        // Display unique IDs (UC3)
        // =========================
        System.out.println("\nUnique Bogie IDs:");
        System.out.println(bogieIds);
    }

    // 🔹 Add bogie with uniqueness check
    public static void addBogie(List<Bogie> list, Set<String> ids, Bogie bogie) {
        if (ids.contains(bogie.id)) {
            System.out.println("Duplicate Bogie ID ignored: " + bogie.id);
            return;
        }

        list.add(bogie);
        ids.add(bogie.id);
        System.out.println("Added: " + bogie);
    }

    // 🔹 Remove bogie
    public static void removeBogie(List<Bogie> list, Set<String> ids, String id) {
        list.removeIf(b -> b.id.equals(id));
        ids.remove(id);
    }

    // 🔹 Display train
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