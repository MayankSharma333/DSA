import java.util.Scanner;

public class multi_5and7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the starting number:");
        int num = sc.nextInt();

        int count = 0; // To count how many valid numbers we found

        System.out.println("First 10 numbers divisible by both 5 and 7:");

        while (count < 10) {
            if (num % 5 == 0 && num % 7 == 0) {
                System.out.println(num);
                count++;
            }
            num++; // Check the next number
        }
    }
}
