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
if you don't use dummy node, need to take care of edge case where slow==head
if(fast==null)
    return head.next;
*/
