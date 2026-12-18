class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long minCost = Long.MAX_VALUE;
            for (int j = i; j < n; j++) {
                long curr = prefNums[j + 1] * (prefCost[j + 1] - prefCost[i]) + dp[j + 1];
                if (curr < minCost) {
                    minCost = curr;
                }
            }
            dp[i] = minCost + (long) k * (prefCost[n] - prefCost[i]);
        }

        return dp[0];
    }
}