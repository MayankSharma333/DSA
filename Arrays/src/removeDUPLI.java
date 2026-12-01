public class removeDUPLI {
    public static void main(String[] args) {
        int arr[]={1, 1, 2, 2, 3, 4, 4};
        int count = 1;  // pehla element hamesha unique
        for(int i=1; i<arr.length; i++){
            if(arr[i] != arr[i-1]){
                count++;

            }
        }
    }
}
