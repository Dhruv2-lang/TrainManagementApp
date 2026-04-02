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

        // Important for Set uniqueness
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
        // UC1: Initialize Train
        // =========================
        LinkedHashSet<Bogie> trainConsist = new LinkedHashSet<>();

        System.out.println("=== UC1: Train Initialized ===");
        displayTrain(trainConsist);

        // =========================
        // UC2 + UC3 + UC4 + UC5
        // =========================
        System.out.println("\n=== Adding Bogies (Ordered + Unique) ===");

        addBogie(trainConsist, new Bogie("B101", "Sleeper", 72));
        addBogie(trainConsist, new Bogie("B102", "AC Chair", 60));
        addBogie(trainConsist, new Bogie("B103", "First Class", 40));

        // Duplicate (ignored automatically)
        addBogie(trainConsist, new Bogie("B101", "Sleeper", 72));

        displayTrain(trainConsist);

        // =========================
        // Remove last bogie (LIFO concept)
        // =========================
        System.out.println("\nRemoving last added bogie...");

        removeLastBogie(trainConsist);

        displayTrain(trainConsist);

        // =========================
        // Check existence
        // =========================
        System.out.println("\nChecking if B101 exists...");
        boolean exists = trainConsist.stream()
                .anyMatch(b -> b.id.equals("B101"));

        System.out.println("B101 exists? " + exists);

        // =========================
        // Show final ordered IDs
        // =========================
        System.out.println("\nFinal Ordered Bogie IDs:");
        for (Bogie b : trainConsist) {
            System.out.print(b.id + " ");
        }
    }

    // 🔹 Add bogie
    public static void addBogie(Set<Bogie> set, Bogie bogie) {
        if (set.add(bogie)) {
            System.out.println("Added: " + bogie);
        } else {
            System.out.println("Duplicate ignored: " + bogie.id);
        }
    }

    // 🔹 Remove last bogie (simulate stack behavior)
    public static void removeLastBogie(LinkedHashSet<Bogie> set) {
        if (set.isEmpty()) return;

        Bogie last = null;
        for (Bogie b : set) {
            last = b;
        }

        if (last != null) {
            set.remove(last);
            System.out.println("Removed: " + last);
        }
    }

    // 🔹 Display train
    public static void displayTrain(Set<Bogie> trainConsist) {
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