import java.util.*;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();

        List<Integer> currentPath = new ArrayList<>();

        dfs(root, targetSum, currentPath, result);

        return result;
    }

    private void dfs(TreeNode node, int remainingSum,
                     List<Integer> currentPath,
                     List<List<Integer>> result) {

        if (node == null) {
            return;
        }

        // Add current node to path
        currentPath.add(node.val);

        // Check whether current node is a leaf
        if (node.left == null && node.right == null) {

            if (node.val == remainingSum) {
                result.add(new ArrayList<>(currentPath));
            }

        } else {
            int newRemainingSum = remainingSum - node.val;

            dfs(node.left, newRemainingSum, currentPath, result);
            dfs(node.right, newRemainingSum, currentPath, result);
        }

        // Backtracking: remove current node
        currentPath.remove(currentPath.size() - 1);
    }
}