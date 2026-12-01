public class missingNumber {
    public static void main(String[] args) {
    int nums[]={1,0,3};

    }
    public int missingNumber(int[] nums) {
        int n= nums.length;
        int sum=n*(n+1)/2;
        int arrSum=0;
      for(int i=0;i< nums.length;i++){
          arrSum = arrSum + nums[i];
      }
        return sum-arrSum;
    }


}
