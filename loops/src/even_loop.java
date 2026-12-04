import java.util.Scanner;

public class even_loop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
       // if(n%2==0)

        for(int i=1;i<=n;i++)

        {                              //You are checking if(n%2==0) inside the loop, which checks if n is even.

            if(i%2==0){           //for odd (i%2==0)
                //But we should check i instead of n because we want to print even numbers from 1 to N.
            System.out.println(i);}
        }


    }
}
