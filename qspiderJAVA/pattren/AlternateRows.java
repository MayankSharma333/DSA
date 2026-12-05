package qspiderJAVA.pattren;

import java.util.Scanner;

public class AlternateRows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {           // rows
            for (int j = 1; j <= 4; j++) {          // fixed 4 columns
                if (i % 2 != 0) {                    // odd row
                    System.out.print("1 ");
                } else {                              // even row
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
