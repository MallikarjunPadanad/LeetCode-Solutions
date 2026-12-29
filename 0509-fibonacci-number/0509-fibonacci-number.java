class Solution {
     public static int[] dp = new int[31];
     public static int mod = 1000000007;

    // public static int fb(int n) {
    //     if (n == 0 || n == 1) {
    //         return n;
    //     }
    //     if (dp[n] != -1) {
    //         return dp[n];
    //     }
    //     return dp[n] = fb(n - 1) + fb(n - 2);
    // }

    // public int fib(int n) {
    //     dp = new int[100005];
    //     Arrays.fill(dp, -1);
    //     return fb(n);

    // }


    public static int f_bu(int n){
        dp = new int[100005];
        dp[0] = 0;
        dp[1] = 1;
        for(int i = 2 ; i <= n ; i++){
            dp[i] = (dp[i-1] + dp[i-2]) % mod;
        }
        return dp[n];
    }

     public int fib(int n) {
        return f_bu(n);

    }
}