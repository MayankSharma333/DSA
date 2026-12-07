public class SeriesPrimenumber {
    public static void main(String[] args) {
        for (int n = 1; n <= 100; n++) {      // har number 1 se 100 tak check karo
            int count = 0;                     // har n ke liye count reset

            for (int i = 1; i <= n; i++) {     // n ke divisors count karo
                if (n % i == 0) {
                    count++;
                }
            }

            if (count == 2)
                System.out.println("Prime Number: " + n);
        }
    }
}