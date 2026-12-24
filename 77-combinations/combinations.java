class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int[] nums = new int[n];
        for(int i = 0 ;i<n;i++){
            nums[i] = i+1;
        }
        solve(0,ans,curr,nums,n,k);
        return ans;
    }
    public void solve(int i , List<List<Integer>> ans , List<Integer> curr,int[] nums,int n,int k){
        if(curr.size()==k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==n||curr.size()>k){
            return;
        }
        curr.add(nums[i]);
        solve(i+1,ans,curr,nums,n,k);
        curr.remove(curr.size()-1);
        solve(i+1,ans,curr,nums,n,k);
    }
}