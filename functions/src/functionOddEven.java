import java.util.Scanner;

public class functionOddEven {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = in.nextInt(); // fix 1
        checkOddEven(num);      // fix 3
        in.close();             // good practice to close the scanner
    }

    static void checkOddEven(int a) { // fix 2: changed function name
        if (a % 2 == 0) {
            System.out.println("Number is even");
        } else {
            System.out.println("Number is odd");
        }
    }
}
