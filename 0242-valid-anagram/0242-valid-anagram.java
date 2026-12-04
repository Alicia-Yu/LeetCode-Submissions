class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false; 
        }
        Map<Character, Integer> sCounts = new HashMap<>();
        Map<Character, Integer> tCounts = new HashMap<>();
        for (char c : s.toCharArray()) {
            if (sCounts.containsKey(c)) {
                sCounts.put(c, sCounts.get(c) + 1); 
            } else {
                sCounts.put(c, 1); 
            }
        }
        for (char c : t.toCharArray()) {
            if (tCounts.containsKey(c)) {
                tCounts.put(c, tCounts.get(c) + 1); 
            } else {
                tCounts.put(c, 1); 
            }
        }
        if (sCounts.equals(tCounts)) {
            return true; 
        }
        return false; 
    }
}