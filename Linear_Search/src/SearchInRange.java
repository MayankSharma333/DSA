public class SearchInRange {
    public static void main(String[] args) {
        int[]arr={18,12,-7,3,14,28};
        int target=14;
        System.out.println(linersearch(arr,target,1,4));
    }
    static int linersearch(int[]arr,int target,int start,int end){
        if(arr.length==0){
            return -1;
        }
        for(int index=start;index<=end;index++){
            //check for the element at every index if it is =target
            int element =arr[index];
            if(element == target){
                return index;
            }
        }
        return -1;
    }
}
