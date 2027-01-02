# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- `0 <= s.length <= 105`
- `s` consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 66 ms (beats 49.91%)  
**Memory:** 47.3 MB (beats 58.87%)  
**Submitted:** 2027-01-02T04:04:35.695Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)