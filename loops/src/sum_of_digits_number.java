import java.util.Scanner;

public class sum_of_digits_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum_of_digits=0;// Variable to store sum
        int original_n = n;  // Store original number (optional)
        while(n>0)
        {
            sum_of_digits+=n%10;//give the last digits of number
            n=n/10;//removes the last digit of number
        }
        System.out.println("sum of digits" + original_n + " = " + sum_of_digits);
    }
}
