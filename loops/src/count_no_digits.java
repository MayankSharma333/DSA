import java.util.Scanner;

public class count_no_digits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int n= sc.nextInt();
       int numofdigit=0;
       int orignal_n = n;
       if(n==0)
       {
           numofdigit=1;
       }
       while(n>0)
       {
           n=n/10;//removes last digit of number
           numofdigit++;
       }

                System.out.println("Number of digits in " + orignal_n + " = " + numofdigit);


    }



}
