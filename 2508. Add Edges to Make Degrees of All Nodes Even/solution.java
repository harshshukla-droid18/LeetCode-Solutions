import java.util.*;

class Solution {

    public boolean isPossible(int n, List<List<Integer>> edges) {

        int[] degree = new int[n + 1];

        Set<Long> existingEdges = new HashSet<>();

        // Step 1: Calculate degree and store existing edges
        for (List<Integer> edge : edges) {

            int u = edge.get(0);
            int v = edge.get(1);

            degree[u]++;
            degree[v]++;

            existingEdges.add(getKey(u, v));
        }

        // Step 2: Find odd-degree nodes
        List<Integer> odd = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (degree[i] % 2 != 0) {
                odd.add(i);
            }
        }

        // Case 1: No odd-degree nodes
        if (odd.size() == 0) {
            return true;
        }

        // Case 2: Exactly 2 odd-degree nodes
        if (odd.size() == 2) {

            int u = odd.get(0);
            int v = odd.get(1);

            // Option 1: Add direct edge
            if (!existingEdges.contains(getKey(u, v))) {
                return true;
            }

            // Option 2: Connect through a third node
            for (int x = 1; x <= n; x++) {

                if (x == u || x == v) {
                    continue;
                }

                if (!existingEdges.contains(getKey(u, x)) &&
                    !existingEdges.contains(getKey(v, x))) {

                    return true;
                }
            }

            return false;
        }

        // Case 3: Exactly 4 odd-degree nodes
        if (odd.size() == 4) {

            int a = odd.get(0);
            int b = odd.get(1);
            int c = odd.get(2);
            int d = odd.get(3);

            // Pair 1
            if (!existingEdges.contains(getKey(a, b)) &&
                !existingEdges.contains(getKey(c, d))) {
                return true;
            }

            // Pair 2
            if (!existingEdges.contains(getKey(a, c)) &&
                !existingEdges.contains(getKey(b, d))) {
                return true;
            }

            // Pair 3
            if (!existingEdges.contains(getKey(a, d)) &&
                !existingEdges.contains(getKey(b, c))) {
                return true;
            }
        }

        return false;
    }

    // Unique key for undirected edge
    private long getKey(int u, int v) {

        int a = Math.min(u, v);
        int b = Math.max(u, v);

        return ((long) a << 32) | b;
    }
}