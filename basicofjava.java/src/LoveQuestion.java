import java.util.Scanner;

public class LoveQuestion {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Step 1: Welcome message
        System.out.println("Hey Sonal, welcome!");

        // Step 2: Ask the user a question
        System.out.print("Are you in love? (yes / no): ");
        String answer = in.nextLine().toLowerCase(); // Convert to lowercase for easy comparison

        // Step 3: Conditional logic based on the answer
        if (answer.equals("yes")) {
            for (int i = 1; i <= 100; i++) {
                System.out.println(i + ". I love you Sonal");
            }
        } else {
            System.out.println("Okay, not a problem.");
            for (int i = 1; i <= 100; i++) {
                System.out.println(i + ". I love you Sonal");
            }
        }

        in.close(); // Close scanner
    }
}
