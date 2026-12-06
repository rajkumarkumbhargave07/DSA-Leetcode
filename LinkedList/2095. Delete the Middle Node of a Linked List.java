class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) 
          return null;

        ListNode slow = head;
        ListNode fast = head.next.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        slow.next = slow.next.next;
        return head;
    }
}




/*
1) If list has 0 or 1 node, return null.
2) Keep slow at head.
3) Keep fast at head.next.next.
4) Move slow by 1 step and fast by 2 steps.
5) When fast reaches the end, slow is before the middle node.
6) Delete middle node: slow.next = slow.next.next
7) Return head.
  */
