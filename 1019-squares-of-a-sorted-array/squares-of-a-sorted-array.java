
class Solution {
    public int[] sortedSquares(int[] nums) {

        int i = 0;

        // Step 1: Square every element
        while(i < nums.length){
            nums[i] = nums[i] * nums[i];
            i++;
        }

        // Step 2: Selection sort
        i = 0;

        while(i < nums.length){
            int min = nums[i];
            int idx = i;

            int j = i + 1;

            while(j < nums.length){
                if(nums[j] < min){
                    min = nums[j];
                    idx = j;
                }
                j++;
            }

            int temp = nums[i];
            nums[i] = nums[idx];
            nums[idx] = temp;

            i++;
        }

        return nums;
    }
}
