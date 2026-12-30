
import java.util.*;

class Solution {
    public int minSubarray(int[] nums, int p) {

        long total = 0;

        for (int num : nums) {
            total += num;
        }

        int remainder = (int) (total % p);

        if (remainder == 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        long prefixSum = 0;
        int minLength = nums.length;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            int currentRemainder = (int) (prefixSum % p);

            int requiredRemainder =
                (currentRemainder - remainder + p) % p;

            if (map.containsKey(requiredRemainder)) {

                int length = i - map.get(requiredRemainder);

                minLength = Math.min(minLength, length);
            }

            map.put(currentRemainder, i);
        }

        return minLength == nums.length ? -1 : minLength;
    }
}
