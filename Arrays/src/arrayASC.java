
public class arrayASC {
    public static void main(String[] args) {
        int nums[] = {3, 7, 1, 5, 9, 4};
        boolean sorted = true;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                sorted = false;
                break;
            }
        }
        System.out.println(sorted);
    }
}