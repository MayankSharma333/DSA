import java.util.Arrays;
import java.util.Scanner;

public class loopInput {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("the array is :");
        int[]arr={1,33,56,67};
        //input using loop
      //  for(int i=0;i< arr.length;i++){
       //     arr[i]=in.nextInt();}

        //another method
      //  for(int i=0;i<arr.length;i++)}

            //System.out.println(arr[i]+" ");}

        // another method
       // for(int num:arr){     // for every element in array print the element
           // System.out.println(num+" ");}//here num represents element of the array


        // another method to string() method (arrays class)  2 string method
        System.out.println(Arrays.toString(arr));

    }
}
