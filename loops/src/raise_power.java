import java.util.Scanner;

public class raise_power {
    public static void main(String[] args) {
        System.out.println("enter the number :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt();
        int ans=1;
        for(int i=1;i<=b;i++){
            ans*=a;
        }
        System.out.println(ans);
    }
}
