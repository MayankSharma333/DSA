public class WaterProblem11 {
    public static void main(String[] args) {
        int []height={1,8,6,5,4,3,2,1};
        int left=0;
        int right=height.length-1;
        int maxArea=0;
        while(left<right){int minHeight;
            if (height[left] < height[right]) {
                minHeight = height[left];
            } else {
                minHeight = height[right];
            }
            int area=((right-left)*minHeight);
            if(maxArea<area){
                maxArea=area;
            }
            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        }
       // return maxArea;
    }
}
