
class Solution {
    public int waysToMakeFair(int[] nums) {

        int leftEven = 0;
        int leftOdd = 0;

        int rightEven = 0;
        int rightOdd = 0;

        // Calculate initial right-side sums
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                rightEven += nums[i];
            } else {
                rightOdd += nums[i];
            }
        }

        int count = 0;

        // Try removing every index
        for (int i = 0; i < nums.length; i++) {

            // Exclude current element from right side
            if (i % 2 == 0) {
                rightEven -= nums[i];
            } else {
                rightOdd -= nums[i];
            }

            // Right-side parity changes after removal
            int evenSum = leftEven + rightOdd;
            int oddSum = leftOdd + rightEven;

            if (evenSum == oddSum) {
                count++;
            }

            // Move current element to left side
            if (i % 2 == 0) {
                leftEven += nums[i];
            } else {
                leftOdd += nums[i];
            }
        }

        return count;
    }
}
