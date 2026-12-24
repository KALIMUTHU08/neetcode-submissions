
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(candidates);

        solve(0, ans, candidates, curr, target);

        return ans;
    }

    public void solve(int i, List<List<Integer>> ans,
                      int[] nums, List<Integer> curr, int target) {

        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if (i == nums.length || target < 0) {
            return;
        }

        for (int j = i; j < nums.length; j++) {

            // Skip duplicates at the same recursion level
            if (j > i && nums[j] == nums[j - 1]) {
                continue;
            }

            if (nums[j] > target) {
                break;
            }

            curr.add(nums[j]);

            solve(j + 1, ans, nums, curr, target - nums[j]);

            curr.remove(curr.size() - 1);
        }
    }
}
