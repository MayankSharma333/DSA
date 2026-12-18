public class Even_number_of_digits_leetcode {
    public static void main(String[] args) {
        int[] arr = {23, 1, 34345, 4567, 79852345};
      //  System.out.println(digits(-5434234)); // Example to check digit count of a single number
        System.out.println(findnums(arr));    // Finds how many numbers in array have even number of digits
    }

    static int findnums(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (even(num)) {
                count++;
            }
        }
        return count;
    }
// function check whether a no contains even digits or not
    static boolean even(int num) {
        int numberOfDigits = digits(num);
        return numberOfDigits % 2 == 0;
    }
//count number of digits i a no.
    static int digits(int num) {
        if (num < 0) {
            num = num*-1; // Convert negative to positive
        }
        if (num == 0)
            return 1;

        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;
        }
        return count;
    }
}
