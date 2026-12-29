class Solution {
    public static int[] dp = new int[100005];

    public static int f_bu(int n) {
        dp = new int[100005];

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public int climbStairs(int n) {
        return f_bu(n);
    }
}