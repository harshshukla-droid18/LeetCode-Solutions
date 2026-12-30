
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] result = new int[n - k + 1];

        int[] deque = new int[n];
        int head = 0;
        int tail = -1;

        for (int right = 0; right < n; right++) {

            // Step 1: Remove expired indices
            while (head <= tail && deque[head] <= right - k) {
                head++;
            }

            // Step 2: Remove smaller or equal elements
            while (head <= tail &&
                   nums[deque[tail]] <= nums[right]) {
                tail--;
            }

            // Step 3: Add current index
            deque[++tail] = right;

            // Step 4: Store maximum for valid window
            if (right >= k - 1) {
                result[right - k + 1] = nums[deque[head]];
            }
        }

        return result;
    }
}
