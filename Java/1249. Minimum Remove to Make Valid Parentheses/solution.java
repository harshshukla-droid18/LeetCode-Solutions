
class Solution {
    public String minRemoveToMakeValid(String s) {

        StringBuilder first = new StringBuilder();
        int open = 0;

        // First pass: Remove invalid closing brackets
        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                open++;
                first.append(ch);
            }

            else if (ch == ')') {

                if (open == 0) {
                    continue;
                }

                open--;
                first.append(ch);
            }

            else {
                first.append(ch);
            }
        }

        // Second pass: Remove extra opening brackets
        StringBuilder result = new StringBuilder();

        for (int i = first.length() - 1; i >= 0; i--) {

            char ch = first.charAt(i);

            if (ch == '(' && open > 0) {
                open--;
                continue;
            }

            result.append(ch);
        }

        return result.reverse().toString();
    }
}
