import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // =========================
        // UC16: Bubble Sort
        // =========================
        System.out.println("=====================================");
        System.out.println(" UC16: Bubble Sort ");
        System.out.println("=====================================\n");

        int[] capacities = {72, 60, 40, 90, 30};

        System.out.print("Before Sorting: ");
        printIntArray(capacities);

        bubbleSort(capacities);

        System.out.print("After Sorting:  ");
        printIntArray(capacities);

        // =========================
        // UC17: Arrays.sort()
        // =========================
        System.out.println("\n=====================================");
        System.out.println(" UC17: Arrays.sort() ");
        System.out.println("=====================================\n");

        String[] bogieTypes = {
                "Sleeper",
                "AC Chair",
                "First Class",
                "General",
                "Second Sitting"
        };

        System.out.print("Before Sorting: ");
        printStringArray(bogieTypes);

        Arrays.sort(bogieTypes);

        System.out.print("After Sorting:  ");
        printStringArray(bogieTypes);
    }

    // =========================
    // UC16 Bubble Sort Method
    // =========================
    public static void bubbleSort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // =========================
    // Helper Methods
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