package qspiderJAVA;

import java.util.Scanner;

public class CharEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a digit character: ");
        char ch = sc.next().charAt(0);

        if (ch >= '0' && ch <= '9') {
            int num = ch - '0';   // char digit ko number mein convert kiya

            if (num % 2 == 0) {
                System.out.println(num + " is Even");
            } else {
                System.out.println(num + " is Odd");
            }
        } else {
            System.out.println("Not a digit");
        }
    }
}
