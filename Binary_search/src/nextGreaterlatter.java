public class nextGreaterlatter {
    public static void main(String[] args) {

    }
    public char nextGreaterlatter(char[]latter,char target){
        int start=0;
        int end=latter.length-1;
        while (start <= end) {
            //find the middle element
            //int mid=(start+end)/2 here might be possible that (start+end) exceeds the range of int in java
            int mid=start+(end-start)/2;
            if(target<latter[mid]){
                end=mid-1;
            }
            else {
                start=mid+1;
            }
        }
        return latter[start % latter.length];
    }
}
 //leetcode744