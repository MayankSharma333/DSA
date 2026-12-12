public class DuplicatesArray {
    public static void main(String[] args) {
        // Example usage
        int[] arr = {2, 2, 2, 3, 4, 2}; // Pivot is at index 4 (element 4)
        System.out.println(findPivotWithDuplicate(arr)); // Output: 4

    }

    static int findPivotWithDuplicate(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: Mid element is greater than next
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            // Case 2: Mid element is less than previous
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // Case 3: Duplicates - skip them
            if (arr[start] == arr[mid] && arr[mid] == arr[end]) {
                // Check if start is pivot
                if (start < end && arr[start] > arr[start + 1]) {
                    return start;
                }
                start++;

                // Check if end is pivot
                if (end > start && arr[end - 1] > arr[end]) {
                    return end - 1;
                }
                end--;
            }

            // Case 4: Left side is sorted, pivot is in right
            else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1; // Pivot not found
    }
}
