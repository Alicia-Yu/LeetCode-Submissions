class Solution {
    public int[] sortArray(int[] nums) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        int minVal = nums[0];
        int maxVal = nums[0];
        for (int i = 0; i < nums.length; i ++) {
            minVal = Math.min(minVal, nums[i]); 
            maxVal = Math.max(maxVal, nums[i]); 
            counts.put(nums[i], counts.getOrDefault(nums[i], 0) + 1); 
        }
        int index = 0;
        for (int v = minVal; v <= maxVal; v ++) {
            while (counts.getOrDefault(v, 0) > 0) {
                nums[index] = v;
                index += 1;
                counts.put(v, counts.get(v) - 1);
            }
        }
        return nums; 
    }
}