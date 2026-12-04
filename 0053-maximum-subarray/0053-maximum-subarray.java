class Solution {
    public int maxSubArray(int[] arr) {
        int n = arr.length;
        int bestEnding = arr[0];
        int ans = arr[0];
        for (int i = 1; i < n; i++) {
            int value1 = bestEnding + arr[i];
            int value2 = arr[i];
            bestEnding = Math.max(value1, value2);
            ans = Math.max(ans, bestEnding);
        }
        System.gc();
        return ans;
    }
}