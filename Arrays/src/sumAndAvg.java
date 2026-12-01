public class sumAndAvg {
    public static void main(String[] args) {
        int arr[]={2,4,6,8};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("sum is  :" + sum);
        int avg=sum/arr.length;
        System.out.println("avg is :" +avg);
    }
}
