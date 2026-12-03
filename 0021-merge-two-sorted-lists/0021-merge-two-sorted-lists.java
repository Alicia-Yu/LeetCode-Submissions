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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode merge = new ListNode(0); 
        ListNode m = merge; 
        while (list1 != null && list2 != null) {
            int val1 = list1.val;
            int val2 = list2.val;
            if (val2 < val1) {
                m.next = new ListNode(val2); 
                m = m.next; 
                list2 = list2.next; 
            } else {
                m.next = new ListNode(val1); 
                m = m.next;
                list1 = list1.next; 
            }
        }
        if (list1 != null) {
            m.next = list1;
        }
        if (list2 != null) {
            m.next = list2; 
        }
        return merge.next; 
    }
}