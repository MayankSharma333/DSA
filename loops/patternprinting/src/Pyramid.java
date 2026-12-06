import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = in.nextInt();
        in.close();

        for (int i = 1; i <= n; i++) {
                                                      // Print spaces for center alignment
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

                                                                 // Print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println(); // Move to the next line
        }
    }
}

