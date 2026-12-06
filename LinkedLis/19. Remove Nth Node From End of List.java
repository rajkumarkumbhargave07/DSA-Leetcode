class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy, fast = dummy;

        // Advance fast so that there are exactly n+1 nodes between slow and fast
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        // Move both until fast reaches the end
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // slow is now the node right before the one to delete
        slow.next = slow.next.next;
        return dummy.next;
    }
}




/*
Algorithm - O(n) time, O(1) space

1) Create a dummy node before head.
2) Initialize fast and slow at dummy.
3) Move fast (n + 1) steps ahead.
4) This creates a gap of n nodes between fast and slow.
5) Move both pointers until fast reaches null.
6) Slow now points to the node before the target node.
7) Remove the target node: slow.next = slow.next.next
8) Return dummy.next.
*/
