class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Process operations
        for (int i = 0; i < operations.length; i++) {

            int oldNum = operations[i][0];
            int newNum = operations[i][1];

            int index = map.get(oldNum);

            map.remove(oldNum);
            map.put(newNum, index);

            nums[index] = newNum;
        }

        return nums;
    }
}