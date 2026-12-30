class Solution {
    public int findGCD(int[] nums) {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // Find minimum and maximum
        for (int num : nums) {

            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        // Calculate GCD using Euclidean Algorithm
        while (max != 0) {

            int remainder = min % max;

            min = max;
            max = remainder;
        }

        return min;
    }
}