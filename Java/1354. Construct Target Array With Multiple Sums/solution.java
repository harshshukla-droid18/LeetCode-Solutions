
import java.util.*;

class Solution {
    public boolean isPossible(int[] target) {

        PriorityQueue<Long> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        long sum = 0;

        for (int num : target) {
            maxHeap.offer((long) num);
            sum += num;
        }

        while (true) {

            long largest = maxHeap.poll();

            // All elements are 1
            if (largest == 1) {
                return true;
            }

            long rest = sum - largest;

            // Impossible cases
            if (rest == 0 || largest <= rest) {
                return false;
            }

            // Remaining elements are all 1
            if (rest == 1) {
                return true;
            }

            // Recover previous value
            long previous = largest % rest;

            if (previous == 0) {
                return false;
            }

            sum = rest + previous;
            maxHeap.offer(previous);
        }
    }
}
