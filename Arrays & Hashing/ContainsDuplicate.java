
import java.util.*;


class Solution {

    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> uniNums = new HashSet<>();

        // for(int num : nums){
        //     uniNums.add(num);
        // }
        // return nums.length != uniNums.size();
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i + 1; j < nums.length; j++){
        //         if(nums[i] == nums[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;
        Set<Integer> uniNums = new HashSet<>();

        for (int num : nums) {
            if (uniNums.contains(num)) {
                return true;
            }
            uniNums.add(num);
        }
        return false;
    }
}
