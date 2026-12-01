import java.util.Arrays;

public class ReverseTheArray {
    public static void main(String[] args) {
        int[] arr = {33, 5, 55, 66, 77}; // Initial array
        reverse(arr); // Reverse the array
        System.out.println(Arrays.toString(arr)); // Print reversed array
    }

    // Method to reverse the array in place
    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end); // Swap elements at start and end
            start++;
            end--;
        }
    }

    // Custom method to swap two elements in the array
    static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
