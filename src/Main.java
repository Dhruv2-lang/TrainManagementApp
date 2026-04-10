import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // =========================
        // UC16: Bubble Sort
        // =========================
        System.out.println("=== UC16: Bubble Sort ===");

        int[] capacities = {72, 60, 40, 90, 30};

        System.out.print("Before: ");
        printIntArray(capacities);

        bubbleSort(capacities);

        System.out.print("After:  ");
        printIntArray(capacities);

        // =========================
        // UC17: Arrays.sort()
        // =========================
        System.out.println("\n=== UC17: Arrays.sort() ===");

        String[] bogieTypes = {
                "Sleeper",
                "AC Chair",
                "First Class",
                "General",
                "Second Sitting"
        };

        System.out.print("Before: ");
        printStringArray(bogieTypes);

        Arrays.sort(bogieTypes);

        System.out.print("After:  ");
        printStringArray(bogieTypes);

        // =========================
        // UC18: Linear Search
        // =========================
        System.out.println("\n=== UC18: Linear Search ===");

        String[] bogieIds = {
                "B101", "B102", "B103", "B104", "B105"
        };

        String target = "B103"; // change this to test

        int index = linearSearch(bogieIds, target);

        if (index != -1) {
            System.out.println("Bogie found at position: " + index);
        } else {
            System.out.println("Bogie not found");
        }
    }

    // =========================
    // UC16: Bubble Sort
    // =========================
    public static void bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // =========================
    // UC18: Linear Search
    // =========================
    public static int linearSearch(String[] arr, String target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].equals(target)) {
                return i;
            }
        }

        return -1;
    }

    // =========================
    // Helpers
    // =========================
    public static void printIntArray(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void printStringArray(String[] arr) {
        for (String s : arr) {
            System.out.print(s + " | ");
        }
        System.out.println();
    }
}