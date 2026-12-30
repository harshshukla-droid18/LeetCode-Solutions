import java.util.*;

class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {

        int INF = 1000000000;

        // Distance matrix
        int[][] dist = new int[n][n];

        // Initialize distances
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        // Build undirected weighted graph
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];

            dist[u][v] = weight;
            dist[v][u] = weight;
        }

        // Floyd-Warshall Algorithm
        for (int via = 0; via < n; via++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (dist[i][via] != INF &&
                        dist[via][j] != INF) {

                        dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][via] + dist[via][j]
                        );
                    }
                }
            }
        }

        int answer = -1;
        int minCount = Integer.MAX_VALUE;

        // Count reachable cities for each city
        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (i != j && dist[i][j] <= distanceThreshold) {
                    count++;
                }
            }

            // Use <= to select the greatest city on ties
            if (count <= minCount) {
                minCount = count;
                answer = i;
            }
        }

        return answer;
    }
}