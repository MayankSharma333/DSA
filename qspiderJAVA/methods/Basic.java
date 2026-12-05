package qspiderJAVA.methods;

import java.util.Scanner;
public class Basic {

public static void  findSQ(int num){
    int result=num*num;
    // for cube num*num*num
        System.out.println(result);
 }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number ");
        int n=sc.nextInt();

        findSQ(n);

    }
}
