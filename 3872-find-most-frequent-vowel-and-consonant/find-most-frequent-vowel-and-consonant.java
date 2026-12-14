class Solution {
    public int maxFreqSum(String s) {
        int[] freq = new int[256];
        char[] a = s.toCharArray();
        int max_c =0, max_v=0;
        for(int i = 0;i<a.length;i++){
            freq[a[i]]++;
            if(a[i]=='a'||a[i]=='e'||a[i]=='i'||a[i]=='o'||a[i]=='u'){
                max_v = Math.max(max_v,freq[a[i]]);
            }
            else{
                max_c = Math.max(max_c,freq[a[i]]);
            }
        }
        return max_c+max_v;
    }
}