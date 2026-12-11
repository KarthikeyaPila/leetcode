/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

public class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode newHead = head;

        //condition to go till the end
        if (head.next != null) {
            newHead = reverseList(head.next);
            // set the head's next next to the current head.
            head.next.next = head;
        }

        // set the first head's next = null.
        head.next = null;

        return newHead;
    }
}
