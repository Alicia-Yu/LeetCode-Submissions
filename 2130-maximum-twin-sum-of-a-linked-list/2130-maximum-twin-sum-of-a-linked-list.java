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
    public int pairSum(ListNode head) {
        int max = 0; 
        ListNode curr = head;
        List<Integer> values = new ArrayList<>();
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next; 
        }
        int i  = 0;
        int j = values.size()-1;
        while (i < j) {
            max = Math.max(max, values.get(i) + values.get(j));
            i ++;
            j --;
        }
        return max; 
    }
}