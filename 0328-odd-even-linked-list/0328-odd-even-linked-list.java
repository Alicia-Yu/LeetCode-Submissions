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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd = new ListNode(0); 
        ListNode o = odd; 
        ListNode even = new ListNode(0); 
        ListNode e = even; 
        int pos = 1; 
        while (head != null) {
            if (pos % 2 == 0) {
                e.next = head; 
                e = e.next; 
            } else {
                o.next = head;
                o = o.next; 
            }
            head = head.next;
            pos ++; 
        }
        e.next = null; 
        o.next = even.next; 
        return odd.next; 
    }
}