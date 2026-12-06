import java.util.Scanner;

public class SaqStar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int r = in.nextInt(); // Number of rows
        int c = in.nextInt(); // Number of columns

        for (int i = 1; i <= r; i++) { // Row loop
            for (int j = 1; j <= c; j++) { // Column loop
                System.out.print("* "); // Print star
            }
            System.out.println(); // Move to next line after printing one row
        }
        in.close(); // Close the Scanner
    }
}
