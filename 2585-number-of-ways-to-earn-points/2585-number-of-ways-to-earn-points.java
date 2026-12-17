
class Solution {
    public int waysToReachTarget(int target, int[][] types) {

        int MOD = 1000000007;

        int[] dp = new int[target + 1];
        dp[0] = 1;

        for (int[] type : types) {

            int count = type[0];
            int marks = type[1];

            int[] next = new int[target + 1];

            for (int j = 0; j <= target; j++) {

                for (int k = 0; k <= count && k * marks <= j; k++) {

                    next[j] = (int) (
                        (next[j] + (long) dp[j - k * marks]) % MOD
                    );
                }
            }

            dp = next;
        }

        return dp[target];
    }
}
