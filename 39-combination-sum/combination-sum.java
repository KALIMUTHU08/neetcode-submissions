class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(0, arr, target, curr, ans);
        return ans;
    }

    private void solve(int i, int[] arr, int target,
                       List<Integer> curr, List<List<Integer>> ans) {

        // Base case: Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        // Base case: Invalid combination
        if (i == arr.length || target < 0) {
            return;
        }

        // 1. Pick the current element
        curr.add(arr[i]);
        solve(i, arr, target - arr[i], curr, ans);

        // Backtracking
        curr.remove(curr.size() - 1);

        // 2. Not Pick
        solve(i + 1, arr, target, curr, ans);
    }
}