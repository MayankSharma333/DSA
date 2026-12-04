
import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number (n): ");
        int n = in.nextInt();

        int sum = findSum(n);

        System.out.println("Sum of first " + n + " natural numbers is: " + sum);

        in.close();
    }

    // Function to calculate sum of first n natural numbers
    static int findSum(int n) {
        return n * (n + 1) / 2;  // Using the formula: n(n+1)/2
    }
}

