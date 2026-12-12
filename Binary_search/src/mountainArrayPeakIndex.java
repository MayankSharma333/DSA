//852  leetcode medium;
public class mountainArrayPeakIndex {
    public static void main(String[] args) {

    }
    public int peakIndexInMountainArray(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                //you are in descending part of the array
                //this  ay be thr ans but look at left
                end=mid;//this is why end!=mid-1;
            }
            else{
                //you are in asc part of array
                start=mid+1;
                //bcoz we know that mid + 1  element >mid element
            }
        }
        //in the end ,start== end and pointing to the largest number bcoz of the 2 checks
        //start and end are alwys trying to find max element in the above 2 checks
        //hence when they are poiting to just one element that is the max one bcoz that is what check says
        //more elebrotation at every point of time for start and end, they have the best possible answer till that time
        //if we are saying that only 1 item is remaning hence bocz of above line that is  the best possible ans.
        return start;
        //or return end both are equal
    }
}
