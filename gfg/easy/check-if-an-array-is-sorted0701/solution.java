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