/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 *
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(TreeNode left, TreeNode right) {
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {

        current = head;

        int size = 0;
        ListNode temp = head;

        // Count linked list nodes
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return buildBST(0, size - 1);
    }

    private TreeNode buildBST(int left, int right) {

        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        // Build left subtree first
        TreeNode leftChild = buildBST(left, mid - 1);

        // Create root using current linked list node
        TreeNode root = new TreeNode(current.val);

        current = current.next;

        // Attach left subtree
        root.left = leftChild;

        // Build right subtree
        root.right = buildBST(mid + 1, right);

        return root;
    }
}