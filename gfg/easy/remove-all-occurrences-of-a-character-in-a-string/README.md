# Remove Occurrences in String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** and a character **c**, the task is to remove all occurrences of the given character from the string.

 **Examples:** 

```
Input: s = "geeksforgeeks", c = 'e'
Output: s = "gksforgks"
Explanation: All four occurrences of 'e' are removed from the string.
``` ```
Input: s = "geeksforgeeks", c = 'g'
Output: s = "eeksforeeks"
Explanation: Both occurrences of 'g' are removed from the string.
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T02:04:08.622Z  

```java
class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        // code here
        recursion(s, c, 0);
    }
    
    public void recursion(StringBuilder s, char c, int idx) {
        if(s.length() == idx) return;
        
        if(s.charAt(idx) == c) {
            
            s.deleteCharAt(idx);
            recursion(s, c, idx);
            
        } else {
            
            recursion(s, c, idx + 1);
            
        }    
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-all-occurrences-of-a-character-in-a-string/1)