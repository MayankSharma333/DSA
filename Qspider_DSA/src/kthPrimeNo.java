import java.util.Scanner;

public class kthPrimeNo {
    public static void main(String[] args) {
        int kth = 10;
        int p_count = 0;
        int i = 1;

        while (p_count < kth) {
            i++;
            int count = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                p_count++;
            }
        }

        System.out.println(kth + "th Prime Number is: " + i);
    }
}