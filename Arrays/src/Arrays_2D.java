import java.util.Scanner;
import java.util.Arrays;

public class Arrays_2D {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[][] arr = new int[3][3]; // 3x3 array
        System.out.println(arr.length);

        System.out.println("Enter 9 elements for a 3x3 array:");

        // input
        for (int row = 0; row < arr.length; row++) {
            //for each col in every row
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = in.nextInt();
            }
        }

        // output
        System.out.println("The 2D array is:");
    //    for (int row = 0; row < arr.length; row++) {
//            //for each col in every row
//            for (int col = 0; col < arr[row].length; col++) {
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println(); // new line after each row
       //     System.out.println(Arrays.toString(arr[row])); // this is another method

        //or incensed for loop
        for (int[]a:arr)
        {
            System.out.println(Arrays.toString(a));
        }
    }
}

