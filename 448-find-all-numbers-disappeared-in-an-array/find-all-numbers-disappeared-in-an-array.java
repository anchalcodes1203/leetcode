
import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        Arrays.sort(nums);

        List<Integer> ans = new ArrayList<>();

        int i = 0;

        for(int j = 1; j <= nums.length; j++){

            while(i < nums.length && nums[i] < j){
                i++;
            }

            if(i == nums.length || nums[i] != j){
                ans.add(j);
            }
        }

        return ans;
    }
}
