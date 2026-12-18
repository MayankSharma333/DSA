import java.util.Arrays;

public class maxValue {
    public static void main(String[] args) {
        int [][] arr={
                {34,54,76},
                {87,98,79},
                {999,78,456},
        };
       int target = 78;
        int[]ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
    }
    static int []search(int [][]arr,int target)
    {
      for(int row=0;row<arr.length;row++){
          for(int col=0;col<arr.length;col++)
          {
              if(arr[row][col]==target){
                  return new int[]{row,col};
          }
          }
      }
      return new int []{-1,-1};
    }
    static int max(int[][]arr){
        int max= Integer.MIN_VALUE;
        for(int[]ints:arr){
            for(int element:ints){
                if(element>max){
                    max=element;
                }
            }
        }
        return max;
    }


}