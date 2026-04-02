 class UseCase16TrainConsistMgmt {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" UC16: Sort Passenger Bogies (Bubble Sort) ");
        System.out.println("=====================================\n");

        // Passenger bogie capacities
        int[] capacities = {72, 60, 40, 90, 30};

        // Display before sorting
        System.out.println("Before Sorting:");
        printArray(capacities);

        // Apply Bubble Sort
        bubbleSort(capacities);

        // Display after sorting
        System.out.println("\nAfter Sorting (Descending):");
        printArray(capacities);
    }

    // 🔹 Bubble Sort Algorithm
    public static void bubbleSort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                // Swap if next element is greater
                if (arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // 🔹 Helper method to print array
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}