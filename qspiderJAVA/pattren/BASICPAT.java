package qspiderJAVA.pattren;

import java.util.Scanner;

public class BASICPAT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {          // rows
            for (int j = 1; j <= n; j++) {      // columns (fixed, n hi rahega)
                System.out.print("* ");
            }
            System.out.println();
        }
       // sc.close();
    }
}