# Generate Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given `n` pairs of parentheses, write a function to *generate all combinations of well-formed parentheses*.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]

```

 **Example 2:** 

```
Input: n = 1
Output: ["()"]

```

 

 **Constraints:** 

- `1 <= n <= 8`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 92.79%)  
**Memory:** 43.9 MB (beats 63.54%)  
**Submitted:** 2026-12-20T06:31:01.950Z  

```java

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        backtrack(result, new StringBuilder(), 0, 0, n);

        return result;
    }

    public void backtrack(List<String> result, StringBuilder current,
                          int open, int close, int n) {

        // Base case: Valid combination of length 2*n
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }

        // Choice 1: Add opening bracket
        if (open < n) {
            current.append('(');

            backtrack(result, current, open + 1, close, n);

            current.deleteCharAt(current.length() - 1); // Backtrack
        }

        // Choice 2: Add closing bracket
        if (close < open) {
            current.append(')');

            backtrack(result, current, open, close + 1, n);

            current.deleteCharAt(current.length() - 1); // Backtrack
        }
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/generate-parentheses/)