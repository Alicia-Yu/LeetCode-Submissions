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
    public boolean isPalindrome(ListNode head) {
        List<Integer> l = new ArrayList<>();
        ListNode dummy = head;
        while (dummy != null) {
            l.add(dummy.val); 
            dummy = dummy.next; 
        }
        int front = 0;
        int back = l.size()-1; 
        while (front < back) {
            if (!l.get(front).equals(l.get(back))){
                return false; 
            }
            front ++;
            back --; 
        }
        return true; 
    }
}