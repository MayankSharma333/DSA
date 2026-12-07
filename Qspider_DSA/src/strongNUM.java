public class strongNUM {
    public static void main(String[] args) {
        int num = 145;
        int original = num;
        int sum = 0;

        while (num != 0) {
            int div = num % 10;
            num = num / 10;

            int fact = 1;
            for (int i = 1; i <= div; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
        }

        if (sum == original) {
            System.out.println(original + " is a Strong Number");
        } else {
            System.out.println(original + " is not a Strong Number");
        }
    }
}