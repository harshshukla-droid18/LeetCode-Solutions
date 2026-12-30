import java.util.*;

class Solution {
    public List<List<String>> findLadders(
            String beginWord,
            String endWord,
            List<String> wordList) {

        List<List<String>> result = new ArrayList<>();

        Set<String> unvisited = new HashSet<>(wordList);

        // End word must exist in dictionary
        if (!unvisited.contains(endWord)) {
            return result;
        }

        unvisited.remove(beginWord);

        // Store all shortest-path parents of each word
        Map<String, List<String>> parents = new HashMap<>();

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        boolean found = false;

        // BFS
        while (!queue.isEmpty() && !found) {

            int size = queue.size();

            Set<String> nextLevel = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();
                char[] chars = current.toCharArray();

                for (int j = 0; j < chars.length; j++) {

                    char original = chars[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        if (ch == original) {
                            continue;
                        }

                        chars[j] = ch;
                        String next = new String(chars);

                        if (unvisited.contains(next)) {

                            parents.computeIfAbsent(
                                next, k -> new ArrayList<>()
                            ).add(current);

                            nextLevel.add(next);

                            if (next.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    chars[j] = original;
                }
            }

            // Remove visited words only after processing
            // the complete BFS level.
            unvisited.removeAll(nextLevel);

            queue.addAll(nextLevel);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            dfs(endWord, beginWord, parents, path, result);
        }

        return result;
    }

    private void dfs(
            String word,
            String beginWord,
            Map<String, List<String>> parents,
            List<String> path,
            List<List<String>> result) {

        path.add(word);

        if (word.equals(beginWord)) {

            List<String> sequence = new ArrayList<>(path);
            Collections.reverse(sequence);
            result.add(sequence);

        } else {

            for (String parent : parents.getOrDefault(
                    word, Collections.emptyList())) {

                dfs(parent, beginWord, parents, path, result);
            }
        }

        path.remove(path.size() - 1);
    }
}