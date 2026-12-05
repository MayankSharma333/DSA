package qspiderJAVA.pattren;

import java.util.Scanner;

public class AlphaSUQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i--) {                    // rows
            char ch = (char) ('A' + i);                  // is row ka letter
            for (int j = 0; j < n; j++) {                // columns fixed (n hi rahega)
                System.out.print(ch + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
