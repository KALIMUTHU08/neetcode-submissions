class Solution {
    public int[] twoSum(int[] nums, int t) {
        int ans[] = new int[2];
        HashMap<Integer,Integer> mp = new HashMap<>();
        int n = nums.length;
        for(int i = 0;i<n;i++){
            mp.put(nums[i],i);
        }
        for(int i = 0;i<n;i++){
            int a = t-nums[i];
            if(mp.containsKey(a)){
                ans[0]=i+1;
                ans[1]=mp.get(a)+1;
                break;
            }
        }
        return ans;
    }
}