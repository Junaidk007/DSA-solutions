class Solution {
    public int sumOfDigits(int n) {
        // code here
        if(n == 0) return 0;
        
        int a = n % 10;
        
        return a + sumOfDigits(n/10);
    }
}