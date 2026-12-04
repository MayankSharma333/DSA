import java.util.Scanner;

public class functionVote {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter the age :");
        int age=in.nextInt();
        vote(age);
        System.out.println(age);
    }
    static int vote( int age) {
        if (age >= 18) {
            System.out.println("you are eligible to vote");
        } else {
            System.out.println("you are not eligible ");
        }
        return age;
    }
}
