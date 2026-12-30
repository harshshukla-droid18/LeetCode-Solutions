class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        // Empty list or single node
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Calculate length and find last node
        int length = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Remove unnecessary full rotations
        k = k % length;

        if (k == 0) {
            return head;
        }

        // Make the list circular
        tail.next = head;

        // Find new tail
        int steps = length - k - 1;

        ListNode newTail = head;

        for (int i = 0; i < steps; i++) {
            newTail = newTail.next;
        }

        // New head is next node of new tail
        ListNode newHead = newTail.next;

        // Break the circular list
        newTail.next = null;

        return newHead;
    }
}