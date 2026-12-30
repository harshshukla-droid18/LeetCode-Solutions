
class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] frequency = new int[n + 1];

        int duplicate = 0;
        int missing = 0;

        for (int num : nums) {
            frequency[num]++;
        }

        for (int i = 1; i <= n; i++) {
            if (frequency[i] == 2) {
                duplicate = i;
            } else if (frequency[i] == 0) {
                missing = i;
            }
        }

        return new int[]{duplicate, missing};
    }
}
