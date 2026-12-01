public class Stock {
    public static void main(String[] args) {
        int[] nums = {7, 1, 5, 3, 6, 4};
        Stock s = new Stock();
        System.out.println(s.maxProfit(nums)); // 5
    }

    public int maxProfit(int[] nums) {
        int buy = Integer.MAX_VALUE;
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < buy) {
                buy = nums[i];              // new lowest price so far
            } else {
                int profit = nums[i] - buy; // sell today
                if (profit > max) {
                    max = profit;
                }
            }
        }
        return max;
    }
}