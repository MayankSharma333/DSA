public class LARGEST2nd {
    public static void main(String[] args) {
        int arr[]={5, 1, 3, 2, 4};
        int max=arr[0];
        int secondLar=Integer.MIN_VALUE;
        for(int i=1;i< arr.length;i++){
            if(arr[i]>max ){
                secondLar=max;
                 max= arr[i];

            }
            else if(arr[i] > secondLar){
                secondLar = arr[i];
            }
        }
        System.out.println("2nd largest :" +secondLar);
    }
}
