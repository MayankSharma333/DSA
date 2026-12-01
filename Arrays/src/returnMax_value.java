import java.util.Scanner;
import java.util.Arrays;

public class returnMax_value {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int[]arr={1,2,23,9,18};
        System.out.println(max(arr));
    }
    static int max(int[]arr)
    {
        int maxval=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>maxval)
            {
                maxval=arr[i];
            }

        }
        return maxval;
    }
}
