class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode current = head;

        while (current != null) {

            // Check whether current value is duplicated
            if (current.next != null &&
                current.val == current.next.val) {

                int duplicateValue = current.val;

                // Skip all nodes having this duplicate value
                while (current != null &&
                       current.val == duplicateValue) {
                    current = current.next;
                }

                prev.next = current;

            } else {

                // Current node is unique
                prev = current;
                current = current.next;
            }
        }

        return dummy.next;
    }
}