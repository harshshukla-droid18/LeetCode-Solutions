class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            ListNode kth = groupPrev;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            if (kth == null) {
                break;
            }

            ListNode groupNext = kth.next;

            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            while (curr != groupNext) {
                ListNode nextNode = curr.next;

                curr.next = prev;

                prev = curr;
                curr = nextNode;
            }

            ListNode oldGroupStart = groupPrev.next;

            groupPrev.next = kth;

            groupPrev = oldGroupStart;
        }

        return dummy.next;
    }
}