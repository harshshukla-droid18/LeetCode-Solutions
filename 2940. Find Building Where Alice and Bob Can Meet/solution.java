import java.util.*;

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {

        int n = heights.length;
        int q = queries.length;

        int[] answer = new int[q];
        Arrays.fill(answer, -1);

        // Queries grouped by the larger starting index
        List<int[]>[] pending = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            pending[i] = new ArrayList<>();
        }

        for (int i = 0; i < q; i++) {

            int a = queries[i][0];
            int b = queries[i][1];

            // Ensure a <= b
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }

            // Both can already meet at building b
            if (a == b || heights[a] < heights[b]) {
                answer[i] = b;
            } else {
                // Need a building to the right of b
                // with height greater than heights[a]
                pending[b].add(new int[]{heights[a], i});
            }
        }

        // Min Heap: {requiredHeight, queryIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(x[0], y[0])
        );

        // Sweep buildings from left to right
        for (int i = 0; i < n; i++) {

            // Resolve previously pending queries
            while (!pq.isEmpty() && pq.peek()[0] < heights[i]) {

                int[] current = pq.poll();

                int queryIndex = current[1];

                answer[queryIndex] = i;
            }

            // Add queries whose right starting position is i
            for (int[] query : pending[i]) {
                pq.offer(query);
            }
        }

        return answer;
    }
}