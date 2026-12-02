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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int n = 0;
        for (ListNode c = head; c != null; c = c.next){
            n ++; 
        }
        k = k%n;
        if (k == 0) {
            return head; 
        }
        ListNode end = head;
        ListNode point = head;
        for (int i = 0; i < k; i ++) {
            end = end.next; 
        }
        while (end.next != null) {
            end = end.next;
            point = point.next; 
        }
        ListNode res = point.next; 
        point.next = null;
        end.next = head;
        return res; 

    }
}