package qspiderJAVA.methods;

public class methodOver {

    static int add(int a, int b) {
        return a + b;
    }


    static int add(int a, int b, int c) {
        return a + b + c;
    }


    static double add(double a, double b) {
        return a + b;
    }


    static String add(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(5, 10));
        System.out.println(add(5, 10, 15));
        System.out.println(add(5.5, 2.5));
        System.out.println(add("Hello ", "World"));
    }
}

