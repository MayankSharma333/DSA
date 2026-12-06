
import java.util.Scanner;

public class numberSquareAlternate {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        for (int i=1;i<=n;i++) {
            for (int j = i; j <= n - 1; j++)
            {
                System.out.print(j);
            }
            for(int k=1;k<=i-1;k++)
            {
                System.out.print(k);
            }
            System.out.println();
        }

    }
}
