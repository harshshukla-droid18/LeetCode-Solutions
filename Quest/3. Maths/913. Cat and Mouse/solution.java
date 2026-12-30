import java.util.*;

class Solution {

    private static final int DRAW = 0;
    private static final int MOUSE_WIN = 1;
    private static final int CAT_WIN = 2;

    private static final int MOUSE_TURN = 0;
    private static final int CAT_TURN = 1;

    public int catMouseGame(int[][] graph) {
        int n = graph.length;

        // color[mouse][cat][turn]
        int[][][] color = new int[n][n][2];

        // degree[mouse][cat][turn]
        int[][][] degree = new int[n][n][2];

        // Initialize degrees
        for (int mouse = 0; mouse < n; mouse++) {
            for (int cat = 0; cat < n; cat++) {

                degree[mouse][cat][MOUSE_TURN] =
                    graph[mouse].length;

                int catDegree = 0;

                for (int next : graph[cat]) {
                    if (next != 0) {
                        catDegree++;
                    }
                }

                degree[mouse][cat][CAT_TURN] = catDegree;
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        // Terminal states:
        // Mouse reaches hole
        for (int cat = 1; cat < n; cat++) {
            color[0][cat][MOUSE_TURN] = MOUSE_WIN;
            color[0][cat][CAT_TURN] = MOUSE_WIN;

            queue.offer(new int[]{
                0, cat, MOUSE_TURN, MOUSE_WIN
            });

            queue.offer(new int[]{
                0, cat, CAT_TURN, MOUSE_WIN
            });
        }

        // Cat catches mouse
        for (int node = 1; node < n; node++) {
            for (int turn = 0; turn < 2; turn++) {
                color[node][node][turn] = CAT_WIN;

                queue.offer(new int[]{
                    node, node, turn, CAT_WIN
                });
            }
        }

        // Retrograde BFS
        while (!queue.isEmpty()) {
            int[] state = queue.poll();

            int mouse = state[0];
            int cat = state[1];
            int turn = state[2];
            int result = state[3];

            // Find all previous states
            for (int[] prev : getParents(
                    graph, mouse, cat, turn)) {

                int prevMouse = prev[0];
                int prevCat = prev[1];
                int prevTurn = prev[2];

                if (color[prevMouse][prevCat][prevTurn] != DRAW) {
                    continue;
                }

                // Previous player can choose a winning move
                boolean mouseCanWin =
                    prevTurn == MOUSE_TURN &&
                    result == MOUSE_WIN;

                boolean catCanWin =
                    prevTurn == CAT_TURN &&
                    result == CAT_WIN;

                if (mouseCanWin || catCanWin) {
                    color[prevMouse][prevCat][prevTurn] = result;

                    queue.offer(new int[]{
                        prevMouse,
                        prevCat,
                        prevTurn,
                        result
                    });

                } else {
                    // This move is not winning for previous player
                    degree[prevMouse][prevCat][prevTurn]--;

                    // All possible moves lead to opponent's win
                    if (degree[prevMouse][prevCat][prevTurn] == 0) {

                        int opponentResult =
                            prevTurn == MOUSE_TURN
                            ? CAT_WIN
                            : MOUSE_WIN;

                        color[prevMouse][prevCat][prevTurn] =
                            opponentResult;

                        queue.offer(new int[]{
                            prevMouse,
                            prevCat,
                            prevTurn,
                            opponentResult
                        });
                    }
                }
            }
        }

        return color[1][2][MOUSE_TURN];
    }

    private List<int[]> getParents(
        int[][] graph,
        int mouse,
        int cat,
        int turn
    ) {
        List<int[]> parents = new ArrayList<>();

        // Current turn is Mouse:
        // Previous turn was Cat
        if (turn == MOUSE_TURN) {
            for (int prevCat : graph[cat]) {
                if (prevCat != 0) {
                    parents.add(new int[]{
                        mouse,
                        prevCat,
                        CAT_TURN
                    });
                }
            }
        }

        // Current turn is Cat:
        // Previous turn was Mouse
        else {
            for (int prevMouse : graph[mouse]) {
                parents.add(new int[]{
                    prevMouse,
                    cat,
                    MOUSE_TURN
                });
            }
        }

        return parents;
    }
}