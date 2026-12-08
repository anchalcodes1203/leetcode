
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long totalSum = 0;
        long leftSum = 0;
        long rightSum = 0;
        long leftAvg = 0;
        long rightAvg = 0;
        long diff = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < nums.length; i++){
            totalSum = totalSum + nums[i];
        }

        for(int i = 0; i < nums.length; i++){

            leftSum = leftSum + nums[i];

            rightSum = totalSum - leftSum;

            leftAvg = leftSum / (i + 1);

            rightAvg = 0;

            if(i != nums.length - 1){
                rightAvg = rightSum / (nums.length - i - 1);
            }

            diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
