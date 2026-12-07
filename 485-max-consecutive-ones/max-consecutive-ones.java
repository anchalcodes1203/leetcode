class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i = 0;
        int j = i;
        int max = 0;
        int count = 0;

        while(j < nums.length){
            if(nums[j] == 1){
                count++;
                j++;
            }
            else{
                max = Math.max(count, max);
                count = 0;
                j++;
            }
            i++;
        }

        max = Math.max(count, max); 

        return max;
    }
}