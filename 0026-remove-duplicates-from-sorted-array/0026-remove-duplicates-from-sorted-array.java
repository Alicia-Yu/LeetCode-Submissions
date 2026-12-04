class Solution {
    public int removeDuplicates(int[] nums) {
        int inserting = 1;
        for (int i = 1; i < nums.length; i ++) {
            if (nums[i - 1] != nums[i]) {
                nums[inserting] = nums[i]; 
                inserting ++; 
            }
        }
        return inserting; 
    }
}