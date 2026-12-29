
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Store prerequisites for every node
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        // dp[mask] = maximum profit for selected nodes
        long[] dp = new long[total];

        // Initialize with -1 (unreachable states)
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Number of nodes already selected
            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip if already selected
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are selected
                if ((pre[i] & mask) == pre[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] 
                                + (long) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
