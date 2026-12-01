import java.util.Scanner;
import java.util.Arrays;

public class ArraysNew_output {
    public static void main(String[] args) {
        System.out.println("The array:");

        int[][] arr = {
                {1, 3, 5, 6},
                {2, 4},
                {7, 8, 9}
        };

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
    }
}
