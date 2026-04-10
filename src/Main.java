import java.util.Arrays;
class UseCaseEmptySearchCheck {

    // 🔹 Custom Exception
    static class EmptyTrainException extends Exception {
        public EmptyTrainException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Search Bogie with Empty Check ");
        System.out.println("=====================================\n");

        // 🔴 Empty train
        String[] bogieIds = {};

        try {
            // Validate before search
            validateTrainNotEmpty(bogieIds);

            // If not empty → proceed
            Arrays.sort(bogieIds);

            int index = binarySearch(bogieIds, "B101");

            if (index != -1) {
                System.out.println("Bogie found at index: " + index);
            } else {
                System.out.println("Bogie not found");
            }

        } catch (EmptyTrainException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // 🔹 Validation Method (UC Goal)
    public static void validateTrainNotEmpty(String[] arr)
            throws EmptyTrainException {

        if (arr.length == 0) {
            throw new EmptyTrainException("Train is empty. Cannot perform search.");
        }
    }

    // 🔹 Binary Search
    public static int binarySearch(String[] arr, String target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) return mid;
            else if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }
}