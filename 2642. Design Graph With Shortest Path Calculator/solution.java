import java.util.*;

class Graph {

    private List<int[]>[] graph;
    private int n;

    public Graph(int n, int[][] edges) {

        this.n = n;

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build initial graph
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            int cost = edge[2];

            graph[from].add(new int[]{to, cost});
        }
    }

    public void addEdge(int[] edge) {

        int from = edge[0];
        int to = edge[1];
        int cost = edge[2];

        graph[from].add(new int[]{to, cost});
    }

    public int shortestPath(int node1, int node2) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Min Heap: {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[node1] = 0;
        pq.offer(new int[]{0, node1});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int currentDist = current[0];
            int node = current[1];

            // Ignore outdated entries
            if (currentDist > dist[node]) {
                continue;
            }

            // Destination reached with minimum distance
            if (node == node2) {
                return currentDist;
            }

            // Explore neighbours
            for (int[] neighbour : graph[node]) {

                int nextNode = neighbour[0];
                int cost = neighbour[1];

                int newDist = currentDist + cost;

                // Relaxation
                if (newDist < dist[nextNode]) {

                    dist[nextNode] = newDist;

                    pq.offer(new int[]{
                        newDist,
                        nextNode
                    });
                }
            }
        }

        return -1;
    }
}