package qspiderJAVA;

import java.util.Scanner;
    public class if_elseBasic {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // 1. Voting eligibility
            int age = sc.nextInt();
            if (age >= 18) System.out.println("Eligible to vote");
            else System.out.println("Not eligible to vote");

            // 2. Positive or negative
            int n = sc.nextInt();
            if (n > 0) System.out.println("Positive");
            else if (n < 0) System.out.println("Negative");
            else System.out.println("Zero");

            // 3. Number is zero or not
            int z = sc.nextInt();
            if (z == 0) System.out.println("Zero");
            else System.out.println("Not zero");

            // 4. Even or odd
            int e = sc.nextInt();
            if (e % 2 == 0) System.out.println("Even");
            else System.out.println("Odd");

            // 5. Number between two given numbers
            int x = sc.nextInt(), low = sc.nextInt(), high = sc.nextInt();
            if (x >= low && x <= high) System.out.println("In range");
            else System.out.println("Not in range");

            // 6. 3-digit number check
            int num = sc.nextInt();
            if (num >= 100 && num <= 999) System.out.println("3 digit number");
            else System.out.println("Not a 3 digit number");

            // 7. Divisible by 5
            int d5 = sc.nextInt();
            if (d5 % 5 == 0) System.out.println("Divisible by 5");
            else System.out.println("Not divisible by 5");

            // 8. Divisible by 7
            int d7 = sc.nextInt();
            if (d7 % 7 == 0) System.out.println("Divisible by 7");
            else System.out.println("Not divisible by 7");

            // 9. Even or odd WITHOUT modulo operator
            int v = sc.nextInt();
            if (v >= 0) {
                int temp = v;
                while (temp >= 2) temp -= 2;
                if (temp == 0) System.out.println("Even");
                else System.out.println("Odd");
            } else {
                int temp = -v;
                while (temp >= 2) temp -= 2;
                if (temp == 0) System.out.println("Even");
                else System.out.println("Odd");
            }
        }
    }


