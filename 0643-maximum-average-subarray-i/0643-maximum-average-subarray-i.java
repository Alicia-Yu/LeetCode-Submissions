class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int s = 0;
        for (int i = 0; i < k; i ++) {
            s += nums[i]; 
        }
        double maxSum = s;
        for (int i  = k; i < nums.length; i ++) {
            s += nums[i];
            s -= nums[i - k]; 
            maxSum = Math.max(maxSum, s);
        }
        return (double) maxSum/k; 
    }
}