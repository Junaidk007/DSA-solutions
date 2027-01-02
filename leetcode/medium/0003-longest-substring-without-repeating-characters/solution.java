class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        HashSet<Character> set = new HashSet<>();
        int maxLen = 0;
        
        for(int i = 0; i < s.length(); i++) {
            char curCh = s.charAt(i);

            while(set.contains(curCh)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(curCh);

            int currLen = i - left + 1;
            maxLen = Math.max(maxLen, currLen);
        }

        return maxLen;
    }
}