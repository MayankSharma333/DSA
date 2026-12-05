package qspiderJAVA;

import java.util.Scanner;
public class Set2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        // 1. Uppercase or not
        if (ch >= 'A' && ch <= 'Z') System.out.println("Uppercase");
        else System.out.println("Not uppercase");

        // 2. Lowercase or not
        if (ch >= 'a' && ch <= 'z') System.out.println("Lowercase");
        else System.out.println("Not lowercase");

        // 3. Alphabet or not
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
            System.out.println("Alphabet");
        else System.out.println("Not alphabet");

        // 4. Digit or not
        if (ch >= '0' && ch <= '9') System.out.println("Digit");
        else System.out.println("Not a digit");

        // 5. Uppercase vowel or not
        if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
            System.out.println("Uppercase vowel");
        else System.out.println("Not uppercase vowel");

        // 6. Lowercase vowel or not
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            System.out.println("Lowercase vowel");
        else System.out.println("Not lowercase vowel");

        // 7. Uppercase consonant or not
        if (ch >= 'A' && ch <= 'Z' &&
                !(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'))
            System.out.println("Uppercase consonant");
        else System.out.println("Not uppercase consonant");

        // 8. Lowercase consonant or not
        if (ch >= 'a' && ch <= 'z' &&
                !(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'))
            System.out.println("Lowercase consonant");
        else System.out.println("Not lowercase consonant");

        // 9. Largest of two
        int a = sc.nextInt(), b = sc.nextInt();
        System.out.println("Largest: " + (a > b ? a : b));

        // 10. Smallest or largest of two
        System.out.println("Smallest: " + (a < b ? a : b));

        // 11. Largest/smallest of 3
        int p = sc.nextInt(), q = sc.nextInt(), r = sc.nextInt();
        int largest3 = (p > q) ? (p > r ? p : r) : (q > r ? q : r);
        int smallest3 = (p < q) ? (p < r ? p : r) : (q < r ? q : r);
        System.out.println("Largest of 3: " + largest3);
        System.out.println("Smallest of 3: " + smallest3);

        // 12. Largest of 3 using logical operators only
        if (p >= q && p >= r) System.out.println("Largest (logical): " + p);
        else if (q >= p && q >= r) System.out.println("Largest (logical): " + q);
        else System.out.println("Largest (logical): " + r);
    }
}