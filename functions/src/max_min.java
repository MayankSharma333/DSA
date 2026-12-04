import java.util.Scanner;

public class max_min {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the numbers: ");
        System.out.print("Enter the 1st number: ");
        int first = in.nextInt();

        System.out.print("Enter the 2nd number: ");
        int second = in.nextInt();

        System.out.print("Enter the 3rd number: ");
        int third = in.nextInt();

        int largest = largest(first, second, third);
        int smallest = smallest(first, second, third);

        System.out.println("Largest is: " + largest);
        System.out.println("Smallest is: " + smallest);

        in.close(); // always close Scanner
    }

    // Define this method outside main
    public static int largest(int first, int second, int third) {
        int max = first;
        if (second > max) {
            max = second;
        }
        if (third > max) {
            max = third;
        }
        return max;
    }

    public static int smallest(int first, int second, int third) {
        int min = first;
        if (second < min) {
            min = second;
        }
        if (third < min) {
            min = third;
        }
        return min;
    }
}
