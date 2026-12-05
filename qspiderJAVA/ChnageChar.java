package qspiderJAVA;

import java.util.Scanner;

public class ChnageChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("the changed number is : ");
        char ch = sc.next().charAt(0);
        if (ch >= 'A' && ch <= 'Z') {
            char lower = (char) (ch + 32);
            System.out.println("changed in lower case :" + lower);
        } else if (ch >= 'a' && ch <= 'z') {
            char upper = (char) (ch - 32);
            System.out.println("Uppercase: " + upper);
        } else {
            System.out.println("Not a letter");
        }

    }
}
