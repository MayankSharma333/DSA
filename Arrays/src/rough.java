import java.util.Arrays;

public class rough {

    public static void  main(String[] args) {

        int nums[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4} ;

        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            currSum+=nums[i];
            if(currSum>maxSum){
                currSum=maxSum;
            }
            if(currSum<0){
                currSum=0;
            }
        }

    }

}