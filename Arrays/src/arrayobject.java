import java.util.Scanner;
import java.util.Arrays;

public class arrayobject {
    public static void main(String[] args ) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the string :");
        String[] str = new String[4];

        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();
        }

        System.out.println(Arrays.toString(str));
    }
}
