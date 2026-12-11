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

 
class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        ListNode curr = head;
        while (curr != null && curr.next != null && curr.next.next != null) {
            // Find the second-to-last node
            ListNode prevLast = curr;
            while (prevLast.next.next != null) {
                prevLast = prevLast.next;
            }

            ListNode last = prevLast.next;
            prevLast.next = null; // Detach last node so there is no cycle

            // Insert last node right after curr
            last.next = curr.next;
            curr.next = last;

            // Advance curr past the newly inserted node
            curr = last.next;
        }
    }
}

