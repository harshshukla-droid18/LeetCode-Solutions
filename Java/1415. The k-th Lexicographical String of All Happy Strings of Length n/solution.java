class Solution {

    private String answer = "";
    private int count;

    public String getHappyString(int n, int k) {

        count = k;

        backtrack(new StringBuilder(), n);

        return answer;
    }

    private void backtrack(StringBuilder current, int n) {

        if (!answer.isEmpty()) {
            return;
        }

        if (current.length() == n) {

            count--;

            if (count == 0) {
                answer = current.toString();
            }

            return;
        }

        for (char ch = 'a'; ch <= 'c'; ch++) {

            int length = current.length();

            // Consecutive characters same nahi hone chahiye
            if (length > 0 && current.charAt(length - 1) == ch) {
                continue;
            }

            current.append(ch);

            backtrack(current, n);

            current.deleteCharAt(current.length() - 1);
        }
    }
}