class Solution {
    public int[] productExceptSelf(int[] nums) {

        int product = 1;
        int zero = 0;
        int i = 0;
        int j = 0;

        int[] answer = new int[nums.length];

        while(j < nums.length) {
            if(nums[j] == 0) {
                zero++;
            }
            else {
                product = product * nums[j];
            }
            j++;
        }

        while(i < nums.length) {
            if(zero > 1) {
                answer[i] = 0;
            }
            else if(zero == 1) {
                if(nums[i] == 0) {
                    answer[i] = product;
                }
                else {
                    answer[i] = 0;
                }
            }
            else {
                answer[i] = product / nums[i];
            }
            i++;
        }

        return answer;
    }
}