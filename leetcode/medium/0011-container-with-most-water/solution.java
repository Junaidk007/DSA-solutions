class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int maxA = 0;

        while(i < j) {
            int w = j - i;
            int h = Math.min(height[i], height[j]);
            if(w*h > maxA) maxA = w*h;
            if(h == height[i]) i++;
            if(h == height[j]) j--;
        }

        return maxA;
    }
}