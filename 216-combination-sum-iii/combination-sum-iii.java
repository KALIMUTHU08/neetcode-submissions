class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int[] nums = new int[9];
        for(int i = 0;i<9;i++){
            nums[i] = i+1;
        }
        solve(0,ans,curr,nums,n,k);
        return ans;
    }
    public void solve(int i , List<List<Integer>> ans , List<Integer> curr,int[] nums, int n , int k){
        if(n==0 && curr.size()==k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==nums.length||curr.size()>k){
            return;
        }
        curr.add(nums[i]);
        solve(i+1,ans,curr,nums,n-nums[i],k);
        curr.remove(curr.size()-1);
        solve(i+1,ans,curr,nums,n,k);
    }
}