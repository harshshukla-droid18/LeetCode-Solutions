import java.util.*;

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {

            // Sabse pehle leftmost node tak jao
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // Stack se node nikalo
            current = stack.pop();

            // Node ki value result mein add karo
            result.add(current.val);

            // Ab right subtree explore karo
            current = current.right;
        }

        return result;
    }
}