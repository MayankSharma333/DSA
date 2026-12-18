public class rough {
    public static void main(String[] args) {
        // int []arr={3,4,8,4,32};
        // System.out.println(min(arr));
    }

    class Solution {
        public int mySqrt(int x) {
            int start = 0;
            int end = x / 2;
            while (start <= end) {
                int mid = start + (end - start) / 2;
                if (mid * mid == x) {
                    return mid;
                } else if (mid * mid < x) {
                    start = mid + 1;
                }
                if (mid * mid > x) {
                    end = mid - 1;
                }
            }
            return x;
        }
    }
}
