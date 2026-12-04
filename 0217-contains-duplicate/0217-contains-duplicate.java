class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> numAppear = new HashMap<>();
        for (int i = 0; i < nums.length; i ++) {
            int number = nums[i];
            if (numAppear.containsKey(number)) {
                return true; 
            }
            numAppear.put(number, 1); 
        }
        return false; 
    }
}