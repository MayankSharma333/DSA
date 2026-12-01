import java.util.Arrays;
public class moveZero {

    public static void main(String[] args) {
        int arr[]={0,1,0,3,12};
        int pos=0;
        for(int i =0;i<arr.length;i++){

            if(arr[i]!=0){

                int temp=arr[i];
                arr[i]=arr[pos];
                arr[pos]=temp;
                pos++;
            }

        }
      //  for(int i = pos; i < arr.length; i++){
           // arr[i] = 0;}
        System.out.println(Arrays.toString(arr));
    }
}
