public class infinteArraySearching {
    //facebook//amazon
    public static void main(String[] args) {
      int []arr={3,4,5,6,7,8,12,17,27,30,33,66,78,89};
      int target=33;
        System.out.println(ans(arr,target));

    }
    static int ans(int[]arr,int target){
        //1st find the range
        //1st start with a box of size 2 then double it
        int start =0;
        int end=1;
        //codition for the target to lie in the range
        while(target>arr[end]){
            int temp=end+1;//this is my new start
            //double the box value
            //end =previous end+sizeof box*2
            end=end+(end-start+1)*2;
            start=temp;

        }
       return binarySearch(arr,target,start,end);
    }
    static int binarySearch(int []arr,int target,int start,int end){
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<arr[mid]){
                end=mid-1;

            } else if (target>arr[mid]) {
                start=mid+1;
            }
            else{
                // ans found
                return  mid;
            }
        }
        return -1;
    }
}
