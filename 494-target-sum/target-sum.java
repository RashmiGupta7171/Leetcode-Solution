
class Solution {

    public int findTargetSumWays(int[] nums, int target) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (Math.abs(target) > sum) {
            return 0;
        }

        int[][] dp = new int[nums.length][2 * sum + 1];

        dp[0][nums[0] + sum]++;
        dp[0][-nums[0] + sum]++;

        for (int i = 1; i < nums.length; i++) {

            for (int j = 0; j <= 2 * sum; j++) {

                if (dp[i - 1][j] > 0) {

                    int plus = j + nums[i];
                    int minus = j - nums[i];

                    dp[i][plus] += dp[i - 1][j];
                    dp[i][minus] += dp[i - 1][j];
                }
            }
        }

        return dp[nums.length - 1][target + sum];
    }
}
