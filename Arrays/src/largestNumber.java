

public class largestNumber {
    public static void main(String[] args) {
        int nums[] = {3, 7, 1, 5, 9, 4};
        int maxNo=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>maxNo){
                maxNo=nums[i];
            }
        }

        System.out.println("Largest: " + maxNo);
    }
}
