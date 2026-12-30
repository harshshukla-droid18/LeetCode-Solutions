class Solution {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int currentNumber) {
        if (node == null) {
            return 0;
        }

        // Current path ka number banao
        currentNumber = currentNumber * 10 + node.val;

        // Leaf node mil gaya
        if (node.left == null && node.right == null) {
            return currentNumber;
        }

        // Left aur right subtree ka sum
        return dfs(node.left, currentNumber)
             + dfs(node.right, currentNumber);
    }
}