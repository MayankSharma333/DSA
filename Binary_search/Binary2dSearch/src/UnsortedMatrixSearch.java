import java.util.Arrays;

public class UnsortedMatrixSearch {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 43},
                {5, 54, 7, 98},
                {9, 10, 4, 87}
        };

        int target = 7;
        int[] result = search(arr, target);

        if (result[0] != -1) {
            System.out.println("Element found at: " + Arrays.toString(result));
        } else {
            System.out.println("Element not found.");
        }
    }

    // Linear search in unsorted 2D matrix
    static int[] search(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {         // Loop through rows
            for (int j = 0; j < matrix[i].length; j++) {  // Loop through columns
                if (matrix[i][j] == target) {
                    return new int[]{i, j};               // Return the position if found
                }
            }
        }
        return new int[]{-1, -1}; // Return -1, -1 if not found
    }
}
