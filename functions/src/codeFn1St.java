import java.util.Scanner;

public class codeFn1St {
    public static void main(String[] args) {
        sum();
      //  sum(); sum();sum(); you can call function again and again .
    }
    static void sum()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("enter the  1st number :");
        int num1= in.nextInt();
        System.out.println("enter the 2nd number  :");
        int num2= in.nextInt();
        int sum=num1+num2;
        System.out.println("the sum =" +sum);
    }

}