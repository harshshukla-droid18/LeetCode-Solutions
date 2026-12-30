import java.util.*;

class Solution {

    private List<int[]>[] graph;
    private int[] values;
    private int[] visited;
    private int maxQuality;

    public int maximalPathQuality(
        int[] values,
        int[][] edges,
        int maxTime
    ) {

        int n = values.length;

        this.values = values;
        this.maxQuality = values[0];

        // Step 1: Build adjacency list
        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int time = edge[2];

            graph[u].add(new int[]{v, time});
            graph[v].add(new int[]{u, time});
        }

        // Step 2: Track visit frequency
        visited = new int[n];
        visited[0] = 1;

        // Step 3: Start DFS from node 0
        dfs(0, 0, values[0], maxTime);

        return maxQuality;
    }

    private void dfs(
        int node,
        int currentTime,
        int currentQuality,
        int maxTime
    ) {

        // Valid path must end at node 0
        if (node == 0) {
            maxQuality = Math.max(maxQuality, currentQuality);
        }

        // Explore neighbouring nodes
        for (int[] neighbour : graph[node]) {

            int nextNode = neighbour[0];
            int travelTime = neighbour[1];

            int newTime = currentTime + travelTime;

            // Time limit exceeded
            if (newTime > maxTime) {
                continue;
            }

            // Add value only on first visit
            boolean firstVisit = visited[nextNode] == 0;

            if (firstVisit) {
                currentQuality += values[nextNode];
            }

            visited[nextNode]++;

            // Recursive DFS
            dfs(
                nextNode,
                newTime,
                currentQuality,
                maxTime
            );

            // Backtracking
            visited[nextNode]--;

            if (firstVisit) {
                currentQuality -= values[nextNode];
            }
        }
    }
}