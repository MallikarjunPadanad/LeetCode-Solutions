
class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        return Math.max(
            maxSum(nums, firstLen, secondLen),
            maxSum(nums, secondLen, firstLen)
        );
    }

    static int maxSum(int[] arr, int L, int M) {
        int n = arr.length;
        int sumL = 0;
        int sumM = 0;

        for (int i = 0; i < L; i++) {
            sumL += arr[i];
        }

        for (int i = L; i < L + M; i++) {
            sumM += arr[i];
        }

        int maxL = sumL;
        int ans = sumL + sumM;

        for (int i = L + M; i < n; i++) {
            sumL += arr[i - M] - arr[i - M - L];
            sumM += arr[i] - arr[i - M];

            maxL = Math.max(maxL, sumL);
            ans = Math.max(ans, maxL + sumM);
        }

        return ans;
    }
}
