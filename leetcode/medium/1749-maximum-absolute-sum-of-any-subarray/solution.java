class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        int minAns = nums[0];
        int maxAns = nums[0];        

        for (int i = 1; i < nums.length; i++) {
            
            min = Math.min(nums[i], min + nums[i]);
            max = Math.max(nums[i], max + nums[i]);

            minAns = Math.min(minAns, min);
            maxAns = Math.max(maxAns, max);
        }

        return Math.max(Math.abs(minAns), Math.abs(maxAns));
    }
}