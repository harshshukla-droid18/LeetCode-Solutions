import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {

        if (source == target) {
            return 0;
        }

        // Map each bus stop to the buses passing through it
        Map<Integer, List<Integer>> stopToBuses = new HashMap<>();

        for (int bus = 0; bus < routes.length; bus++) {
            for (int stop : routes[bus]) {
                stopToBuses
                    .computeIfAbsent(stop, k -> new ArrayList<>())
                    .add(bus);
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();

        // Track visited stops and buses separately
        Set<Integer> visitedStops = new HashSet<>();
        boolean[] visitedBuses = new boolean[routes.length];

        queue.offer(source);
        visitedStops.add(source);

        int busesTaken = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();
            busesTaken++;

            // Process all stops at the current BFS level
            for (int i = 0; i < size; i++) {

                int currentStop = queue.poll();

                // Find all buses available at this stop
                List<Integer> availableBuses =
                    stopToBuses.get(currentStop);

                if (availableBuses == null) {
                    continue;
                }

                for (int bus : availableBuses) {

                    if (visitedBuses[bus]) {
                        continue;
                    }

                    visitedBuses[bus] = true;

                    // Explore every stop on this bus route
                    for (int nextStop : routes[bus]) {

                        if (nextStop == target) {
                            return busesTaken;
                        }

                        if (!visitedStops.contains(nextStop)) {
                            visitedStops.add(nextStop);
                            queue.offer(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}
