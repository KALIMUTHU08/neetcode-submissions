class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        int[] ans = new int[2];
        for(int i = 0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        boolean[] visit = new boolean[256];
        int j = 0;
        for(int i = 0;i<nums.length;i++){
            if(mp.get(nums[i])==2&&visit[nums[i]]!=true){
                ans[j++] = nums[i];
            }
                visit[nums[i]] = true;
            
        }
        return ans;
    }
}