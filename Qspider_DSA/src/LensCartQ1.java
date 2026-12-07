public class LensCartQ1 {
    public static void main(String[] args) {

        double price = 1000;
        int age = 33;
        double dp = price;

        if (age > 13 && age < 19) {
            dp = price - (price * 0.05);

            if (dp > 5000) {
                dp = dp - (dp * 0.05);
            }
        }
        else if (age >= 20 && age < 29) {
            dp = price - (price * 0.06);

            if (dp > 5000) {
                dp = dp - (dp * 0.06);
            }
        }
        else if (age > 29) {
            dp = price - (price * 0.15);
        }
        double da = price - dp;

        System.out.println("Your total bill is: " + price);
        System.out.println("Your discounted bill is: " + dp);
        System.out.println("Your discounted bill is: " + da);

    }
}