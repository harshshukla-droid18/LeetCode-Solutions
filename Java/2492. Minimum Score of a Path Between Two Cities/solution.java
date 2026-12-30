import java.util.*;

class Solution {

    private List<int[]>[] graph;
    private boolean[] visited;
    private int minScore;

    public int minScore(int n, int[][] roads) {

        // Step 1: Build adjacency list
        graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] road : roads) {

            int u = road[0];
            int v = road[1];
            int distance = road[2];

            graph[u].add(new int[]{v, distance});
            graph[v].add(new int[]{u, distance});
        }

        // Step 2: Initialize visited and minimum score
        visited = new boolean[n + 1];
        minScore = Integer.MAX_VALUE;

        // Step 3: Start DFS from city 1
        dfs(1);

        return minScore;
    }

    private void dfs(int city) {

        visited[city] = true;

        for (int[] neighbour : graph[city]) {

            int nextCity = neighbour[0];
            int distance = neighbour[1];

            // Update minimum road distance
            minScore = Math.min(minScore, distance);

            // Explore unvisited city
            if (!visited[nextCity]) {
                dfs(nextCity);
            }
        }
    }
}