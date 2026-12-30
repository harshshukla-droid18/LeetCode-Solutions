class Solution {

    private int[] parent;
    private int[] size;

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];
        size = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        // Step 2: Process requests in given order
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already connected
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Step 3: Check all restrictions
            for (int[] restriction : restrictions) {

                int rootX = find(restriction[0]);
                int rootY = find(restriction[1]);

                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {

                    valid = false;
                    break;
                }
            }

            // Step 4: Merge only if request is valid
            if (valid) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by size
    private void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}