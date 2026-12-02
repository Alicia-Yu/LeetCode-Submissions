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
    public ListNode partition(ListNode head, int x) {
        ListNode end = new ListNode(0);
        ListNode e = end; 
        ListNode start = new ListNode(0);
        ListNode s = start; 
        while (head != null) {
            int curr = head.val; 
            if (curr < x ) {
                s.next = head; 
                s = s.next; 
            } else {
                e.next = head;
                e = e.next;
            }
            head = head.next; 
        }
        e.next = null;
        s.next = end.next; 
        return start.next;
    }
}