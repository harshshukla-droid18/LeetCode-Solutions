import java.util.*;

class Solution {
    public String longestWord(String[] words) {

        Set<String> set = new HashSet<>(Arrays.asList(words));

        // Lexicographical order mein sort karo
        Arrays.sort(words);

        String answer = "";

        for (String word : words) {

            boolean valid = true;

            // Check every prefix of current word
            for (int i = 1; i < word.length(); i++) {

                String prefix = word.substring(0, i);

                if (!set.contains(prefix)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {

                if (word.length() > answer.length()) {
                    answer = word;
                }
            }
        }

        return answer;
    }
}