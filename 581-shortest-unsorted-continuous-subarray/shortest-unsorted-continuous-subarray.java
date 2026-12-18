class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int num[] = new int[n];
        for(int i = 0;i<n;i++){
            num[i] = nums[i];
        }
        int min = n-1, max = 0;
        Arrays.sort(num);
        int cnt = 0;
        for(int i = 0;i<n;i++){
            if(num[i]!=nums[i]){
                max = Math.max(max,i);
                min = Math.min(min,i);
                cnt = 1;
            }
        }
        if(cnt==0) return 0;
        return max-min+1;
    }
}