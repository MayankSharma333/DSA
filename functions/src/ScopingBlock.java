public class ScopingBlock {
    public static void main(String[] args) {
        int a = 10;
        int b = 30;
        String name = "Mayank";
        a = 100;
        System.out.println(a);

        int c = 99;
        name = "Sharma";
        System.out.println(name);

        {
            // This is a separate block, but variables from the outer scope are accessible
            System.out.println(a);
            System.out.println(name);
        }

        // Calling the static method
        random(85);
    }

    // Static method should be outside main()
    static void random(int marks) {
        int num = 67;
        System.out.println(num);
        System.out.println(marks);
    }
}

