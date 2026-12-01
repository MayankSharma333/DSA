import java.util.Scanner;
public class takinginput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name :");
        String name = sc.nextLine();
        System.out.println("name is :"+name);
        System.out.println("enter your lucky no. : ");
        int num1=sc.nextInt();
        System.out.println("lucky no. is :"+num1);
    }

}
