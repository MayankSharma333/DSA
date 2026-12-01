public class rotateArray {
    public static void main(String[] args) {
        int nums[]={1,2,3,4,5,6,7};
        int k=3;
        int newArr[] = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            newArr[(i + k) % nums.length] = nums[i];
        }

        // Loop 2 - wapas nums mein copy karo
        for(int i = 0; i < nums.length; i++){
            nums[i] = newArr[i];
        }
    }
    }

