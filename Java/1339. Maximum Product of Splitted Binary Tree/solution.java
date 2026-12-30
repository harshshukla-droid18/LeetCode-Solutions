
import java.util.*;

class Solution {
    public int maxProduct(TreeNode root) {

        long MOD = 1_000_000_007L;

        List<TreeNode> order = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();

        stack.push(root);

        long totalSum = 0;

        // Step 1: Collect nodes and calculate total sum
        while (!stack.isEmpty()) {

            TreeNode node = stack.pop();

            order.add(node);
            totalSum += node.val;

            if (node.left != null) {
                stack.push(node.left);
            }

            if (node.right != null) {
                stack.push(node.right);
            }
        }

        long maxProduct = 0;

        // Step 2: Process nodes in reverse order
        for (int i = order.size() - 1; i >= 0; i--) {

            TreeNode node = order.get(i);

            long leftSum = (node.left == null)
                    ? 0
                    : node.left.val;

            long rightSum = (node.right == null)
                    ? 0
                    : node.right.val;

            // Calculate current subtree sum
            long subtreeSum = node.val + leftSum + rightSum;

            // Store subtree sum for parent
            node.val = (int) subtreeSum;

            // Calculate product by removing parent edge
            if (node != root) {

                long product =
                    subtreeSum * (totalSum - subtreeSum);

                maxProduct = Math.max(maxProduct, product);
            }
        }

        return (int) (maxProduct % MOD);
    }
}
