class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(arr);
        solve(0,arr,curr,ans);
        return ans;
    }
    private void solve(int i , int[] arr,List<Integer> curr,List<List<Integer>>ans){
        //Base case: rea
        if(i==arr.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        //1.Pick the current element
        curr.add(arr[i]);
        solve(i+1,arr,curr,ans);
        curr.remove(curr.size()-1);
        while(i+1<arr.length&&arr[i]==arr[i+1]) i++;
        //2.Not Pick
        solve(i+1,arr,curr,ans);
    }
}