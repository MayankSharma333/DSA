public class palindrom {
    public static void main(String[] args) {
        int arr[]={1,2,3,2,1};
        int start=0;
        int end=arr.length-1;
        for(int i=0;i<arr.length;i++){
            if(arr[start]==arr[end]){
                start++;
                end--;

            }
            else{
                System.out.println("not a palindrom");
            }

        }
        System.out.println("it is a palindrom");
    }
}
