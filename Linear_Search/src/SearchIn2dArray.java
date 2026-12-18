
import java.util.Arrays;

public class SearchIn2dArray {
    public static void main(String[] args) {
        int [][]arr={
                {22,44,5},
                {55,66,7},
                {46,34,54},

        };
        int target=34;
  int[]ans=search(arr,target);  //formate of return value{row and col}
        System.out.println(Arrays.toString(ans));//to convert the array into a human-readable string like:Arrays.toString
    }
    static int[] search(int[][]arr,int target){
        for (int row=0;row<arr.length;row++){
            for(int col=0;col<arr.length;col++){ //arr[row].length gives us how many columns are in that specific row.
                if(arr[row][col]==target){               // Why not arr.length here?
                    return new int[]{row,col};                 //arr.length gives number of rows.
                                                                //But arr[row].length gives number of columns in that row.
                }
            }
        }
        return new int[]{-1,-1};
    }
}
