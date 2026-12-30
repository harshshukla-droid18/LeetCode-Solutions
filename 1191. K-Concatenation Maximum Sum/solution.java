class Solution {

    private static final int MOD = 1_000_000_007;

    public int kConcatenationMaxSum(int[] arr, int k) {

        long totalSum = 0;

        long currentSum = 0;
        long maxSubarraySum = 0;

        long maxPrefixSum = 0;
        long maxSuffixSum = 0;

        // Calculate total sum and Kadane's maximum subarray sum
        for (int num : arr) {

            totalSum += num;

            currentSum = Math.max(0, currentSum + num);

            maxSubarraySum = Math.max(maxSubarraySum, currentSum);
        }

        // Calculate maximum prefix sum
        long prefixSum = 0;

        for (int num : arr) {

            prefixSum += num;

            maxPrefixSum = Math.max(maxPrefixSum, prefixSum);
        }

        // Calculate maximum suffix sum
        long suffixSum = 0;

        for (int i = arr.length - 1; i >= 0; i--) {

            suffixSum += arr[i];

            maxSuffixSum = Math.max(maxSuffixSum, suffixSum);
        }

        long answer;

        if (k == 1) {

            answer = maxSubarraySum;

        } else {

            answer = maxPrefixSum + maxSuffixSum;

            // If total sum is positive, middle copies contribute
            if (totalSum > 0) {

                answer += (long) (k - 2) * totalSum;
            }

            answer = Math.max(answer, maxSubarraySum);
        }

        return (int) (answer % MOD);
    }
}