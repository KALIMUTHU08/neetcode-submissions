class Solution {
    // public int[] twoSum(int[] nums, int t) {
    //     int ans[] = new int[2];
    //     HashMap<Integer,Integer> mp = new HashMap<>();
    //     int n = nums.length;
    //     for(int i = 0;i<n;i++){
    //         mp.put(nums[i],i);
    //     }
    //     for(int i = 0;i<n;i++){
    //         int a = t-nums[i];
    //         if(mp.containsKey(a)){
    //             ans[0]=i+1;
    //             ans[1]=mp.get(a)+1;
    //             break;
    //         }
    //     }
    //     return ans;
    // }


     public int[] twoSum(int[] nums, int t){
        int[] ans=new int[2];
        int n = nums.length;
        int a = 0;
        int b = n-1;
        while(a<b){
            int add = nums[a]+nums[b];
            if(add==t){
                ans[0] = a+1;
                ans[1] = b+1;
                break;
            }
            else if(add>t) b--;
            else a++;
        }
        return ans;
     }



}