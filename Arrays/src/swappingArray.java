import java.util.Scanner;
import java.util.Arrays;
public class swappingArray {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int []arr={1,3,23,9,81};
        swap(arr,1,2);
        System.out.println(Arrays.toString(arr));
    }
    static  void swap(int[]arr,int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }

}
