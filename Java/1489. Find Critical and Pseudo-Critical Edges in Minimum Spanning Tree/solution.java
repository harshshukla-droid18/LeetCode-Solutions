import java.util.*;

class Solution {

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] edges) {

        int m = edges.length;

        // Store: {u, v, weight, originalIndex}
        int[][] sortedEdges = new int[m][4];

        for (int i = 0; i < m; i++) {
            sortedEdges[i] = new int[]{
                edges[i][0],
                edges[i][1],
                edges[i][2],
                i
            };
        }

        // Sort edges by weight
        Arrays.sort(sortedEdges,
            (a, b) -> Integer.compare(a[2], b[2]));

        // Calculate original MST weight
        int mstWeight = kruskal(n, sortedEdges, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            int originalIndex = sortedEdges[i][3];

            // Test 1: Exclude current edge
            int weightWithoutEdge = kruskal(
                n, sortedEdges, originalIndex, -1
            );

            if (weightWithoutEdge > mstWeight) {
                critical.add(originalIndex);
            } 
            else {

                // Test 2: Forcefully include current edge
                int weightWithEdge = kruskal(
                    n, sortedEdges, -1, i
                );

                if (weightWithEdge == mstWeight) {
                    pseudoCritical.add(originalIndex);
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        result.add(critical);
        result.add(pseudoCritical);

        return result;
    }

    private int kruskal(
            int n,
            int[][] edges,
            int skipIndex,
            int forceIndex) {

        DSU dsu = new DSU(n);

        int totalWeight = 0;
        int edgesUsed = 0;

        // Forcefully include the selected edge
        if (forceIndex != -1) {

            int[] edge = edges[forceIndex];

            dsu.union(edge[0], edge[1]);

            totalWeight += edge[2];
            edgesUsed++;
        }

        // Apply Kruskal's algorithm
        for (int i = 0; i < edges.length; i++) {

            int[] edge = edges[i];

            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            int originalIndex = edge[3];

            // Skip the excluded edge
            if (originalIndex == skipIndex) {
                continue;
            }

            // Avoid processing forced edge again
            if (i == forceIndex) {
                continue;
            }

            // Add edge only if it does not create a cycle
            if (dsu.union(u, v)) {

                totalWeight += weight;
                edgesUsed++;

                if (edgesUsed == n - 1) {
                    break;
                }
            }
        }

        // If we cannot connect all vertices, MST is impossible
        if (edgesUsed != n - 1) {
            return Integer.MAX_VALUE;
        }

        return totalWeight;
    }

    // Disjoint Set Union
    class DSU {

        int[] parent;
        int[] rank;

        DSU(int n) {

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {

            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        boolean union(int x, int y) {

            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY) {
                return false;
            }

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            }
            else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            }
            else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }

            return true;
        }
    }
}