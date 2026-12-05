package qspiderJAVA.pattren;

import java.util.Scanner;

public class PeintoneZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n= sc.nextInt();
        for(int i =1;i<n;i++){
            for(int j= i;j<n;j++) {
                if (j % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }

        }
    }
}
