
//Largest of 3
//Input:  a = 10, b = 25, c = 15
//Output: 25

public class Largest3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        int c = 15;
        if (a > b && a > c) {
            System.out.println(a);
        }
        else if (b > a && b > c) {
            System.out.println(b);

        }
         else {
            System.out.println(c);

        }
    }
}