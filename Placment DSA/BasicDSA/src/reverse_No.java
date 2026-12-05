import java.util.Scanner;

public class reverse_No {
    public static void main(String[] args) {
        int a=1234;
        int rev = 0;
        while (a != 0) {
            int n = a % 10;
            rev = rev * 10 + n;    // digit rev mein jod raha hai
            a = a / 10;
        }
        System.out.println(rev);   // end mein ek baar print
    }
}
