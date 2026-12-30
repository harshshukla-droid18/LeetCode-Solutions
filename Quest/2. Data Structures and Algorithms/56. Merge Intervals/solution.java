
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort by starting point
        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        List<int[]> result = new ArrayList<>();

        // Step 2: Add first interval
        result.add(intervals[0]);

        // Step 3: Merge overlapping intervals
        for (int i = 1; i < intervals.length; i++) {

            int[] current = intervals[i];

            int[] previous = result.get(result.size() - 1);

            if (current[0] <= previous[1]) {

                previous[1] = Math.max(
                    previous[1],
                    current[1]
                );

            } else {

                result.add(current);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
