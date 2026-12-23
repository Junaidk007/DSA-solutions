class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve(res, candidates, target, 0, 0, temp);
        return res;
    }

    public void solve(List<List<Integer>> res, int[] nums, int tar, int sum, int idx, List<Integer> temp) {
        if(idx == nums.length) {
            if(sum == tar) res.add(new ArrayList<>(temp));
            return;
        }

        solve(res, nums, tar, sum, idx+1, temp);

        if(sum + nums[idx] <= tar) {
            sum += nums[idx];
            temp.add(nums[idx]);
            solve(res, nums, tar, sum, idx, temp);
            temp.remove(temp.size() - 1);
            sum -= nums[idx];
        }
    }
}