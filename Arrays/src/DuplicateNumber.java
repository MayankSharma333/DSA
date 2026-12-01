import java.util.*;

public class DuplicateNumber {

    public static void main(String[] args) {
        int nums[] = {4,3,2,7,8,2,3,1};

        List<Integer> result = findDuplicates(nums);
        System.out.println(result);
    }

    public static List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] == nums[j]){
                    if(!result.contains(nums[i])) { // avoid duplicate entries
                        result.add(nums[i]);
                    }
                }
            }
        }
        return result;
    }
}