import java.util.Scanner;

public class trianglePattren {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n= in.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++){ //The condition j <= i ensures that the number of stars printed increases as the row number increases.
                                                  //If it were j <= n instead of j <= i, every row would have n stars, forming a square instead of a triangle.

                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
