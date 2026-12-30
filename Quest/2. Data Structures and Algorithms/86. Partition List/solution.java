class Solution {
    public ListNode partition(ListNode head, int x) {

        ListNode smallerDummy = new ListNode(0);
        ListNode greaterDummy = new ListNode(0);

        ListNode smaller = smallerDummy;
        ListNode greater = greaterDummy;

        while (head != null) {

            if (head.val < x) {
                smaller.next = head;
                smaller = smaller.next;
            } else {
                greater.next = head;
                greater = greater.next;
            }

            head = head.next;
        }

        // Greater/equal partition ko terminate karo
        greater.next = null;

        // Dono partitions connect karo
        smaller.next = greaterDummy.next;

        return smallerDummy.next;
    }
}