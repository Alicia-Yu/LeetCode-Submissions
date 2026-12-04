class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n; 
        }
        int oneStep = 1;
        int twoStep = 2;
        int total = 0;
        for (int i = 3; i <= n; i ++) {
            total = oneStep + twoStep;
            oneStep = twoStep;
            twoStep = total;
        }
        return twoStep; 

    }
}