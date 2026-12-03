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
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] res = new int [m][n];
        for (int i = 0; i < m; i ++) {
            for (int j = 0; j < n; j ++) {
                res[i][j] = -1;
            }
        }
        int topRow = 0;
        int bottomRow = m - 1;
        int leftCol = 0;
        int rightCol = n - 1;
        while (head != null && topRow <= bottomRow && leftCol <= rightCol) {
            //top row
            for (int c = leftCol; c <= rightCol && head != null; c++) {
                res[topRow][c] = head.val;
                head = head.next;
            }
            //right col
            for (int r = topRow + 1; r <= bottomRow && head != null; r ++) {
                    res[r][rightCol] = head.val;
                    head = head.next;
            }
            //bottom row
            for (int c = rightCol - 1; c >= leftCol && head != null; c --)  {
                res[bottomRow][c] = head.val;
                head = head.next; 
            }
            //left col
            for (int r = bottomRow - 1; r > topRow && head != null; r --) {
                res[r][leftCol] = head.val;
                head = head.next;
            }
            topRow ++;
            bottomRow --;
            leftCol ++;
            rightCol --; 
        }
        return res; 
    }
}