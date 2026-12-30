
import java.util.*;

class Solution {
    public int[] minEdgeReversals(int n, int[][] edges) {

        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 1: Build directed weighted adjacency list
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            // Original direction u -> v: cost 0
            graph.get(u).add(new int[]{v, 0});

            // Reverse direction v -> u: cost 1
            graph.get(v).add(new int[]{u, 1});
        }

        int[] answer = new int[n];
        int[] parent = new int[n];
        int[] parentCost = new int[n];

        Arrays.fill(parent, -1);

        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        // Step 2: Calculate answer for root node 0
        parent[0] = 0;
        queue.offer(0);

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int[] edge : graph.get(node)) {

                int next = edge[0];
                int cost = edge[1];

                if (parent[next] != -1) {
                    continue;
                }

                parent[next] = node;
                parentCost[next] = cost;

                answer[0] += cost;

                queue.offer(next);
            }
        }

        // Step 3: Rerooting DP
        for (int i = 1; i < order.size(); i++) {

            int node = order.get(i);
            int p = parent[node];

            if (parentCost[node] == 0) {
                answer[node] = answer[p] + 1;
            } else {
                answer[node] = answer[p] - 1;
            }
        }

        return answer;
    }
}
