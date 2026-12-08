class Solution {
    public void sortColors(int[] nums) {
        HashMap<Integer, Integer> m = new HashMap<>();
        int min = 1000;
        int max = 0;
        for (int i = 0; i < nums.length; i ++) {
            if (m.containsKey(nums[i])) {
                m.put(nums[i], m.get(nums[i]) + 1); 
            } else {
                m.put(nums[i], 1); 
            }
            min = Math.min(min, nums[i]);
            max = Math.max(max, nums[i]); 
        }
        int index = 0;
        for (int i = min; i <= max; i ++) {
            while(m.getOrDefault(i, 0) > 0) {
                nums[index] = i;
                index ++;
                m.put(i, m.get(i) - 1); 
            }
        }
    }
}