import java.util.*;

class Solution {

    public long minimumWeight(
            int n,
            int[][] edges,
            int src1,
            int src2,
            int dest) {

        // Original graph and reversed graph
        List<int[]>[] graph = new ArrayList[n];
        List<int[]>[] reverseGraph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            reverseGraph[i] = new ArrayList<>();
        }

        // Build both graphs
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            graph[u].add(new int[]{v, w});
            reverseGraph[v].add(new int[]{u, w});
        }

        // Shortest distances from src1
        long[] dist1 = dijkstra(graph, src1);

        // Shortest distances from src2
        long[] dist2 = dijkstra(graph, src2);

        // Shortest distances from dest in reversed graph
        long[] dist3 = dijkstra(reverseGraph, dest);

        long answer = Long.MAX_VALUE;

        // Find the best common meeting node
        for (int i = 0; i < n; i++) {

            if (dist1[i] == Long.MAX_VALUE ||
                dist2[i] == Long.MAX_VALUE ||
                dist3[i] == Long.MAX_VALUE) {
                continue;
            }

            long total = dist1[i] + dist2[i] + dist3[i];

            answer = Math.min(answer, total);
        }

        return answer == Long.MAX_VALUE ? -1 : answer;
    }

    private long[] dijkstra(List<int[]>[] graph, int source) {

        int n = graph.length;

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        dist[source] = 0;
        pq.offer(new long[]{0, source});

        while (!pq.isEmpty()) {

            long[] current = pq.poll();

            long currentDist = current[0];
            int node = (int) current[1];

            // Skip outdated entries
            if (currentDist > dist[node]) {
                continue;
            }

            for (int[] neighbour : graph[node]) {

                int nextNode = neighbour[0];
                int weight = neighbour[1];

                long newDist = currentDist + weight;

                if (newDist < dist[nextNode]) {

                    dist[nextNode] = newDist;

                    pq.offer(new long[]{
                        newDist,
                        nextNode
                    });
                }
            }
        }

        return dist;
    }
}
