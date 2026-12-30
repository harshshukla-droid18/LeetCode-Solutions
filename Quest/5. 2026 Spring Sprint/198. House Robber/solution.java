class Solution {
    public int rob(int[] nums) {

        int prev2 = 0;
        int prev1 = 0;

        for (int money : nums) {

            int current = Math.max(
                prev1,          // Current house skip karo
                prev2 + money   // Current house rob karo
            );

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}