public class maxDIFF {
    public static void main(String[] args) {
        int nums[]={2, 3, 10, 6, 4, 8, 1};
        int minVal=nums[0];
        int maxval=Integer.MIN_VALUE;
        for(int i=1;i< nums.length;i++){
            if (nums[i]-minVal>maxval){
               maxval=nums[i]-minVal;
            }
            if(nums[i]<minVal){
                minVal = nums[i];
            }
        }
        System.out.println(maxval);
    }
}
