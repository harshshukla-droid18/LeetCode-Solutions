import java.util.*;

class Solution {

    private List<Integer>[] graph;
    private boolean[] visited;

    private int nodeCount;
    private int degreeSum;

    public int countCompleteComponents(int n, int[][] edges) {

        // Step 1: Build adjacency list
        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        visited = new boolean[n];

        int completeCount = 0;

        // Step 2: Find connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                nodeCount = 0;
                degreeSum = 0;

                // Step 3: Traverse component
                dfs(i);

                // Step 4: Calculate actual edges
                int actualEdges = degreeSum / 2;

                // Step 5: Calculate required edges
                int requiredEdges =
                    nodeCount * (nodeCount - 1) / 2;

                if (actualEdges == requiredEdges) {
                    completeCount++;
                }
            }
        }

        return completeCount;
    }

    private void dfs(int node) {

        visited[node] = true;

        nodeCount++;

        degreeSum += graph[node].size();

        for (int neighbour : graph[node]) {

            if (!visited[neighbour]) {
                dfs(neighbour);
            }
        }
    }
}