import java.util.*;

class Solution {
    public List<String> watchedVideosByFriends(
            List<List<String>> watchedVideos,
            int[][] friends,
            int id,
            int level) {

        int n = friends.length;

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(id);
        visited[id] = true;

        // BFS to reach the required level
        int currentLevel = 0;

        while (!queue.isEmpty() && currentLevel < level) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int person = queue.poll();

                for (int friend : friends[person]) {
                    if (!visited[friend]) {
                        visited[friend] = true;
                        queue.offer(friend);
                    }
                }
            }

            currentLevel++;
        }

        // Count videos watched by people at required level
        Map<String, Integer> frequency = new HashMap<>();

        while (!queue.isEmpty()) {
            int person = queue.poll();

            for (String video : watchedVideos.get(person)) {
                frequency.put(
                    video,
                    frequency.getOrDefault(video, 0) + 1
                );
            }
        }

        // Sort videos by frequency, then alphabetically
        List<String> result = new ArrayList<>(frequency.keySet());

        result.sort((a, b) -> {
            int freqCompare = frequency.get(a) - frequency.get(b);

            if (freqCompare != 0) {
                return freqCompare;
            }

            return a.compareTo(b);
        });

        return result;
    }
}