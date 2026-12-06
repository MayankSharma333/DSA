import java.util.Scanner;

public class odd_evenSquare {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n= in.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
            {
                if((i+j)%2==0){
                    System.out.print(1);
                }
                else
                {System.out.print(2);}
            }
            System.out.println();
        }
    }
}
