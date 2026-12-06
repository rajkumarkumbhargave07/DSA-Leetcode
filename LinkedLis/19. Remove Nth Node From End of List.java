class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head, slow = head;
        // fast is n steps ahead
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        // Case 1: removing the head (Use dummy node if this condition to be removed.)
        if (fast == null) {
            return head.next;
        }
        // Case 2: stop with slow at the node BEFORE the target
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
