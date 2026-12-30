class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        // Base case: Node not found
        if (root == null) {
            return null;
        }

        // Search in left subtree
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }

        // Search in right subtree
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }

        // Node found
        else {

            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            // Find inorder successor (minimum in right subtree)
            TreeNode successor = findMin(root.right);

            // Replace current node's value
            root.val = successor.val;

            // Delete successor from right subtree
            root.right = deleteNode(root.right, successor.val);
        }

        return root;
    }

    // Find minimum node in BST
    private TreeNode findMin(TreeNode node) {

        while (node.left != null) {
            node = node.left;
        }

        return node;
    }
}