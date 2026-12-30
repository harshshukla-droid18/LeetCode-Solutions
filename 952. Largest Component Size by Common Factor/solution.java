import java.util.*;

class Solution {

    private int[] parent;
    private int[] size;

    public int largestComponentSize(int[] nums) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        parent = new int[max + 1];
        size = new int[max + 1];

        // Step 1: Initialize DSU
        for (int i = 1; i <= max; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 2: Connect numbers using prime factors
        int[] factorOwner = new int[max + 1];
        Arrays.fill(factorOwner, -1);

        for (int num : nums) {

            int x = num;

            for (int factor = 2;
                 factor * factor <= x;
                 factor++) {

                if (x % factor == 0) {

                    if (factorOwner[factor] == -1) {
                        factorOwner[factor] = num;
                    } else {
                        union(num, factorOwner[factor]);
                    }

                    // Remove repeated occurrences of this factor
                    while (x % factor == 0) {
                        x /= factor;
                    }
                }
            }

            // Remaining prime factor
            if (x > 1) {

                if (factorOwner[x] == -1) {
                    factorOwner[x] = num;
                } else {
                    union(num, factorOwner[x]);
                }
            }
        }

        // Step 3: Find largest component
        int answer = 1;

        for (int num : nums) {
            int root = find(num);
            answer = Math.max(answer, size[root]);
        }

        return answer;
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