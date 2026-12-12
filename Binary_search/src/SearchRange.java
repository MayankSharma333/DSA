public class SearchRange {
    public static void main(String[] args) {
    }
     public int[]searchrange(int []nums,int target){
        int[]ans={-1,-1};
        //check for the firest occurence if target at first
         int start=search(nums,target,true);// Find first index
         int end=search(nums,target,false);// Find last index
         ans[0]=start;
         ans[1]=end;
         return ans;
     }
     int search(int[] nums, int target,boolean findStartIndex) {
        int ans=-1;
        int start =0;
        int end=nums.length-1;
        while(start<=end){
            // find the middle element
            int mid=start+(end-start)/2;
            if(target<nums[mid]){
                end=mid-1;

            } else if (target>nums[mid]) {
                start=mid+1;

            }
            else{
                //potential ans. found
                ans=mid;
                if(findStartIndex)
                {
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        } return ans;

    }
}//34
