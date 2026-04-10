
import java.util.Arrays;
import java.util.Scanner;

class UseCaseBinarySearch {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Binary Search: Find Bogie ID ");
        System.out.println("=====================================\n");

        // Sorted Bogie IDs
        String[] bogieIds = {
                "B101", "B102", "B103", "B104", "B105"
        };

        // Ensure sorted (important)
        Arrays.sort(bogieIds);

        System.out.print("Available Bogie IDs: ");
        printArray(bogieIds);

        // User input
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter Bogie ID to search: ");
        String target = sc.nextLine();

        // Binary Search
        int result = binarySearch(bogieIds, target);

        if (result != -1) {
            System.out.println("✅ Bogie Found at index: " + result);
        } else {
            System.out.println("❌ Bogie NOT found");
        }

        sc.close();
    }

    // 🔹 Binary Search Method
    public static int binarySearch(String[] arr, String target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int compare = arr[mid].compareTo(target);

            if (compare == 0) {
                return mid; // found
            } else if (compare < 0) {
                left = mid + 1; // search right
            } else {
                right = mid - 1; // search left
            }
        }

        return -1; // not found
    }

    // 🔹 Helper method
    public static void printArray(String[] arr) {
        for (String s : arr) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}