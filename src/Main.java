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
        LinkedList<Bogie> trainConsist = new LinkedList<>();
        Set<String> bogieIds = new HashSet<>();

        System.out.println("=== UC1: Train Initialized ===");
        displayTrain(trainConsist);

        // =========================
        // UC2 + UC3 + UC4: Add Bogies
        // =========================
        System.out.println("\n=== Adding Bogies (Ordered + Unique) ===");

        addBogie(trainConsist, bogieIds, new Bogie("B101", "Sleeper", 72));
        addBogie(trainConsist, bogieIds, new Bogie("B102", "AC Chair", 60));
        addBogie(trainConsist, bogieIds, new Bogie("B103", "First Class", 40));

        // Duplicate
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
        System.out.println("B101 exists? " + bogieIds.contains("B101"));

        // =========================
        // Show ordered IDs (UC4)
        // =========================
        System.out.println("\nOrdered Bogie IDs:");
        for (Bogie b : trainConsist) {
            System.out.print(b.id + " ");
        }
    }

    // 🔹 Add bogie (unique + ordered)
    public static void addBogie(LinkedList<Bogie> list, Set<String> ids, Bogie bogie) {
        if (ids.contains(bogie.id)) {
            System.out.println("Duplicate ignored: " + bogie.id);
            return;
        }

        list.add(bogie);   // maintains order
        ids.add(bogie.id); // ensures uniqueness

        System.out.println("Added: " + bogie);
    }

    // 🔹 Remove bogie
    public static void removeBogie(LinkedList<Bogie> list, Set<String> ids, String id) {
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

        int i = 1;
        for (Bogie b : trainConsist) {
            System.out.println(i++ + ". " + b);
        }
    }
}