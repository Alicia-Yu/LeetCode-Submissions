class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> l = new HashMap<>();
        int longest = 0;
        int left = 0;
        int right = 0; 
        while (right < s.length()) {
            char letter = s.charAt(right);
            l.put(letter, l.getOrDefault(letter, 0) + 1);
            while (l.get(letter) > 1) {
                char i = s.charAt(left); 
                l.put(i, l.get(i) - 1); 
                left ++; 
            }
            longest = Math.max(longest, right - left + 1); 
            right ++; 
        }
        return longest; 
    }
}