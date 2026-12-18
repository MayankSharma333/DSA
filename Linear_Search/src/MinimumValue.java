public class MinimumValue {
    public static void main(String[] args) {
        int[]arr={18,13,7,87,14,65};
        System.out.println(min(arr));
    }
    //assume arr.lenght!=0
    //return the minimum value in the array
    static int min(int[]arr){
        int ans=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<ans){
                ans=arr[i];
            }
        }
        return ans;
    }
}
