
public class FirstCode {
    public static void main(String[] args) {
        int[]nums={23,45,1,2,3,6,-3,-16,11,28};
        int target=11;
        int ans=linersearch(nums,target);
        System.out.println(ans);
    }
    // search in the array return the index if item is found
    // otherwise if item not found return -1
    static int linersearch(int[]arr,int target){
        if(arr.length==0){
            return -1;
        }
        //run a for loop

        for(int index=0;index<arr.length;index++){
            //check for every element at every index if it is target
            int element=arr[index];
            if(element==target){
                return index;
            }
        }
        // this line will execute if none of the return statements above have executed
        //hence the target not found
        return -1;
    }

}


