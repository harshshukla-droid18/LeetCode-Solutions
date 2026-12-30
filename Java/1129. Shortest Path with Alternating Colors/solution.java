import java.util.*;

class Solution {
    public int[] shortestAlternatingPaths(
            int n, int[][] redEdges, int[][] blueEdges) {

        List<Integer>[] redGraph = new ArrayList[n];
        List<Integer>[] blueGraph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            redGraph[i] = new ArrayList<>();
            blueGraph[i] = new ArrayList<>();
        }

        // Build red graph
        for (int[] edge : redEdges) {
            redGraph[edge[0]].add(edge[1]);
        }

        // Build blue graph
        for (int[] edge : blueEdges) {
            blueGraph[edge[0]].add(edge[1]);
        }

        int[] answer = new int[n];
        Arrays.fill(answer, -1);
        answer[0] = 0;

        // visited[node][0] = reached using red edge
        // visited[node][1] = reached using blue edge
        boolean[][] visited = new boolean[n][2];

        Queue<int[]> queue = new ArrayDeque<>();

        // {node, lastEdgeColor, distance}
        // 0 = red, 1 = blue

        // Start with both possible previous colours
        queue.offer(new int[]{0, 0, 0});
        queue.offer(new int[]{0, 1, 0});

        visited[0][0] = true;
        visited[0][1] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            int node = current[0];
            int lastColor = current[1];
            int distance = current[2];

            // Update shortest distance
            if (answer[node] == -1 || distance < answer[node]) {
                answer[node] = distance;
            }

            // Select opposite colour graph
            List<Integer>[] nextGraph =
                    (lastColor == 0) ? blueGraph : redGraph;

            int nextColor = 1 - lastColor;

            for (int neighbour : nextGraph[node]) {

                if (!visited[neighbour][nextColor]) {

                    visited[neighbour][nextColor] = true;

                    queue.offer(new int[]{
                        neighbour,
                        nextColor,
                        distance + 1
                    });
                }
            }
        }

        return answer;
    }
}