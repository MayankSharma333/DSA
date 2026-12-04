import java.util.Scanner;

public class reverse_the_digit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=0;
        while(n>0)
                                                 // Step	n (Number)	n % 10 (Last Digit)	ans = ans*10 + n%10 (Reversed Number)	n /= 10 (Remove Last Digit)
                                                         //   1	1234	4	0*10 + 4 = 4	    123
                                                           // 2	123	    3   4*10 + 3 = 43	    12
                                                          //  3	12	    2	43*10 + 2 = 432	    1
                                                        //    4	1	    1	432*10 + 1 = 4321	0
                                                         //   5	0 (Stop)	-	✅ Final Answer: 4321	-//
        {
            ans=ans*10+n%10;          //Multiply ans by 10 (to shift digits to the left).
                                         // Add the last digit (n % 10) to ans.
            n/=10;
        }
        System.out.println(ans);
    }
}
