import java.awt.*;
import java.util.Scanner;

public class primeNumbers {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        boolean ans=isprime(n);
        System.out.println(ans);
    }

    static boolean isprime(int n){
        if(n<=1){  //If n is 1 or less, it is not prime, so the function returns false.
            return false;
        }
        int c=2;
        while (c*c<=n){    //The loop runs as long as c * c ≤ n (i.e., c ≤ √n).//We start checking from c = 2 (smallest prime).


            if(n%c==0)   //If n is divisible by c, then n is not a prime number, so return false.
            {
                return false;
            }
           c++;
        }
        return c*c>n;
    }
}
