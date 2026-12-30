import java.util.*;

class Solution {

    public boolean validPath(
        int n,
        int[][] edges,
        int source,
        int destination
    ) {

        // Source and destination are same
        if (source == destination) {
            return true;
        }

        // Step 1: Build adjacency list
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        // Step 2: Visited array
        boolean[] visited = new boolean[n];

        // Step 3: Start DFS
        return dfs(source, destination, graph, visited);
    }

    private boolean dfs(
        int node,
        int destination,
        List<Integer>[] graph,
        boolean[] visited
    ) {

        if (node == destination) {
            return true;
        }

        visited[node] = true;

        for (int neighbour : graph[node]) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, destination, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}