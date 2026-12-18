 public class MaxWealth {
    public static void main(String[] args) {
        int[][] arr = {
                {2, 1, 3},
                {3, 4, 2}
        };

        System.out.println("Maximum Wealth: " + maxwealth(arr));
    }

    public static int maxwealth(int[][] accounts) {
        int ans = Integer.MIN_VALUE;

        for (int person = 0; person < accounts.length; person++) {
            int sum = 0;
            for (int account = 0; account < accounts[person].length; account++) {
                sum += accounts[person][account];
            }
            if (sum > ans) {
                ans = sum;
            }
        }

        return ans;
    }
}
