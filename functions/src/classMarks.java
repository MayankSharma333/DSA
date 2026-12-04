import java.util.Scanner;

public class classMarks {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your marks: ");
        int marks = in.nextInt(); // ✅ use only this, don't overwrite with 100

        exam(marks); // function call
        in.close();
    }

    static int exam(int marks) {
        if (marks >= 91 && marks <= 100) {
            System.out.println("You scored AA in exam.");
        } else if (marks >= 81 && marks <= 90) {
            System.out.println("You scored AB in exam.");
        } else if (marks >= 71 && marks <= 80) {
            System.out.println("You scored BB in exam.");
        } else if (marks >= 61 && marks <= 70) {
            System.out.println("You scored BC in exam.");
        } else if (marks >= 51 && marks <= 60) {
            System.out.println("You scored CC in exam.");
        } else if (marks >= 41 && marks <= 50) {
            System.out.println("You scored DD in exam.");
        } else if (marks <= 40) {
            System.out.println("You are FAIL in exam.");
        } else {
            System.out.println("Invalid marks. Please enter between 0 to 100.");
        }
        return marks;
    }
}
