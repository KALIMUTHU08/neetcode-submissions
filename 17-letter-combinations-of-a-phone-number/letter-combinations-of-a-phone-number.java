
class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits.length() == 0) {
            return ans;
        }
        String[] nums = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };
        StringBuilder curr = new StringBuilder();
        solve(0, ans, curr, digits, nums);
        return ans;
    }
    public void solve(int i, List<String> ans,
                      StringBuilder curr,
                      String digits, String[] nums) {
        if (i == digits.length()) {
            ans.add(curr.toString());
            return;
        }
        String letters = nums[digits.charAt(i) - '0'];
        for (int j = 0; j < letters.length(); j++) {
            // Pick
            curr.append(letters.charAt(j));
            solve(i + 1, ans, curr, digits, nums);
            // Backtrack
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
