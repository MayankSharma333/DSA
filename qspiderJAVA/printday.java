package qspiderJAVA;

import java.util.Scanner;

public class printday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("the day is :");
        int n = sc.nextInt();
        if (n == 1) {
            System.out.println("31 days");
        } else if (n == 2) {
            System.out.println("28 days");
        } else if (n == 3) {
            System.out.println("31 days");
        } else if (n == 4) {
            System.out.println("30 days");
        } else if (n == 5) {
            System.out.println("31 days");
        } else if (n == 6) {
            System.out.println("30 days");
        } else if (n == 7) {
            System.out.println("31 days");
        } else if (n == 8) {
            System.out.println("31 days");
        } else if (n == 9) {
            System.out.println("30 days");
        } else if (n == 10) {
            System.out.println("31 days");
        } else if (n == 11) {
            System.out.println("30 days");
        } else if (n == 12) {
            System.out.println("31 days");
        } else {
            System.out.println("Invalid month number");
        }
    }
}
