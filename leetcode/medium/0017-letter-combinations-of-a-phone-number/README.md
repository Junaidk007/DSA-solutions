# Letter Combinations of a Phone Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string containing digits from `2-9` inclusive, return all possible letter combinations that the number could represent. Return the answer in **any order**.

A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

 

Original
Java
 **Example 1:** 

```
Input: digits = "23"
Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]

```

 **Example 2:** 

```
Input: digits = "2"
Output: ["a","b","c"]

```

 

 **Constraints:** 

- `1 <= digits.length <= 4`
- `digits[i]` is a digit in the range `['2', '9']`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 55.47%)  
**Memory:** 43.4 MB (beats 33.29%)  
**Submitted:** 2026-12-22T03:57:03.381Z  

```java
class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        int n = digits.length();
        StringBuilder s = new StringBuilder("");
        recursion(digits, n, s, ans, 0);
        return ans;

    }

    public void recursion(String digits, int n, StringBuilder s, List<String> ans, int idx) {
        HashMap<Character,String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        if(idx == n) {
            ans.add(s.toString());
            return;
        }

        String choice = map.get(digits.charAt(idx));

        for(int i = 0; i < choice.length(); i++) {
            s.append(choice.charAt(i));
            recursion(digits, n, s, ans, idx + 1);
            s.deleteCharAt(s.length() - 1);
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)