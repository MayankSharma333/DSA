import java.util.Scanner;
public class sum_of_natural {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number:");
        int n = sc.nextInt();
        int sum =0;
        int num=1;

        while(num<=n)

        {
           // This prints sum at **each step before adding num**
            sum=sum+num;
            num++;


        }
        System.out.println(sum);//This prints **only the final sum after the loop completes**
    }

    }

