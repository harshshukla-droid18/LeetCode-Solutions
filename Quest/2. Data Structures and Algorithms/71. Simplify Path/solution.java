
import java.util.*;

class Solution {
    public String simplifyPath(String path) {

        Deque<String> stack = new ArrayDeque<>();

        // Split path using slash
        String[] parts = path.split("/");

        for (String part : parts) {

            // Ignore empty parts and current directory
            if (part.isEmpty() || part.equals(".")) {
                continue;
            }

            // Move to parent directory
            else if (part.equals("..")) {

                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            }

            // Normal directory name
            else {
                stack.addLast(part);
            }
        }

        // Build canonical path
        StringBuilder result = new StringBuilder();

        for (String directory : stack) {
            result.append("/");
            result.append(directory);
        }

        // Empty stack means root directory
        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}
