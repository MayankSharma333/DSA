package qspiderJAVA.pattren;

import java.util.Scanner;

public class ContinuousAlphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        char ch = 'a';                              // ek hi variable, bahar declare

        for (int i = 1; i <= n; i++) {               // rows
            for (int j = 1; j <= i; j++) {           // columns depend on row
                System.out.print(ch + " ");
                ch++;                                // HAR PRINT KE BAAD increment
            }
            System.out.println();
        }

        sc.close();
    }
}
