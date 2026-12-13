import java.util.Arrays;

public class unsortedMatrix {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 43},
                {5, 54, 7, 98},
                {9, 10, 4, 87}
        };
        System.out.println(Arrays.toString(search(arr,7)));
    }

    //search in the row provided between the cols provided
    static int[] binarySearch(int[][] matrix, int row, int cStart, int cEnd, int target) {
        while (cStart <= cEnd) {
            int mid = (cStart + (cEnd - cStart)) / 2;
            if (matrix[row][mid] == target) {
                return new int[]{row, mid};
            }
            if (matrix[row][mid] < target) {
                cStart = mid + 1;
            } else {
                cEnd = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    static int[] search(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;//be continues matrix may empty
        if (rows == 1) {
            return binarySearch(matrix, 0, 0, cols - 1, target);

        }
        int Rstart = 0;
        int Rend = rows - 1;
        int Cmid = cols / 2;
        //run the loop till 2 roes are remaining
        while (Rstart < (Rend - 1)) {
            //while this is true if will have more than 2 rows
            int mid = Rstart + (Rend - Rstart) / 2;
            if (matrix[mid][Cmid] == target) {
                return new int[]{mid, Cmid};
            }
            if (matrix[mid][Cmid] < target) {
                Rstart = mid;
            } else {
                Rend = mid;
            }
            //now we have two rows
            // check whether the target is in the col of 2 rows
            if (matrix[Rstart][Cmid] == target) {
                return new int[]{Rstart, Cmid};
            }
            if (matrix[Rstart + 1][Cmid] == target) {
                return new int[]{Rstart + 1, Cmid};
            }
            //search in the first half
            if (target < matrix[Rstart][Cmid - 1]) {
                return binarySearch(matrix, Rstart, 0, Cmid - 1, target);

            }
            //search in 2nd half
            if (target >= matrix[Rstart][Cmid + 1] && target <= matrix[Rstart][cols - 1]) {
                return binarySearch(matrix, Rstart, Cmid + 1, cols - 1, target);
            }
            //search in 3rd half
            if (target <= matrix[Rstart][Cmid - 1]) {
                return binarySearch(matrix, Rstart + 1, 0, Cmid - 1, target);
            } else {
                return binarySearch(matrix, Rstart + 1, Cmid + 1, cols - 1, target);
            }
        }
        return new int[] {-1,-1};
    }
}

