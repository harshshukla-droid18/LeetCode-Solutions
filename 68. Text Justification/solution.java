
import java.util.*;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();

        int n = words.length;
        int i = 0;

        while (i < n) {

            int j = i;
            int totalChars = 0;

            // Step 1: Find maximum words that fit in this line
            while (j < n &&
                   totalChars + words[j].length() + (j - i) <= maxWidth) {

                totalChars += words[j].length();
                j++;
            }

            int wordCount = j - i;
            int totalSpaces = maxWidth - totalChars;

            StringBuilder line = new StringBuilder();

            // Step 2: Last line or single-word line
            if (j == n || wordCount == 1) {

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {
                        line.append(' ');
                    }
                }

                // Add remaining spaces at the end
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            }

            // Step 3: Fully justify normal lines
            else {

                int gaps = wordCount - 1;

                int spacesPerGap = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j - 1; k++) {

                    line.append(words[k]);

                    int spaces = spacesPerGap;

                    // Left gaps get extra spaces
                    if (k - i < extraSpaces) {
                        spaces++;
                    }

                    for (int s = 0; s < spaces; s++) {
                        line.append(' ');
                    }
                }

                // Append last word
                line.append(words[j - 1]);
            }

            result.add(line.toString());

            // Move to next line
            i = j;
        }

        return result;
    }
}
