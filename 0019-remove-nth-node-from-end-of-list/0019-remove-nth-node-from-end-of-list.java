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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null; 
        }
        int l = 0;
        ListNode dummy = head;
        while (dummy != null) {
            l ++;
            dummy = dummy.next;
        }
        ListNode d = new ListNode(0);
        d.next = head; 
        ListNode prev = d; 
        for (int i = 0; i < l - n; i ++) {
            prev = prev.next; 

        }
        prev.next = prev.next.next; 
        return d.next; 
    }
}