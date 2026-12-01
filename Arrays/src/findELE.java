public class findELE {
    public static void main(String[] args) {
        int nums[]={3, 7, 1, 5, 9, 4};
        int target =9;
        int index=-1;
        for(int i=0;i< nums.length;i++){
            if(nums[i]==target){
               // index = i;
               // break;
                System.out.println(i);
            }
        }

    }
}
