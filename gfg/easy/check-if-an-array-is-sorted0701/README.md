# Check Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**, check whether it is sorted in non-decreasing order. Return true if it is sorted otherwise false.

 **Examples:** 

```
Input: arr[] = [10, 20, 30, 40, 50]
Output: true
Explanation: The given array is sorted.
```

```
Input: arr[] = [90, 80, 100, 70, 40, 30]
Output: false
Explanation: The given array is not sorted.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T05:47:46.858Z  

```java
class Solution {
    public boolean isSorted(int[] arr) {
        // code here
        return checkSort(arr, 0);
    }
    
    public boolean checkSort(int[] arr, int idx) {
        
        if(idx == arr.length-1) return true;
        
        if(arr[idx] > arr[idx + 1]) return false;
        
        return checkSort(arr, idx + 1);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-an-array-is-sorted0701/1)