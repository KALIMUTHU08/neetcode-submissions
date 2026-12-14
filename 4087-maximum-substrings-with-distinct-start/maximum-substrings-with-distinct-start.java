class Solution {
    public int maxDistinct(String s) {
        char[] a = s.toCharArray();
        int[] freq = new int[256];
        int cnt = 0;
        for(char b:a){
            freq[b]++;
            if(freq[b]==1) cnt++;
        }
        return cnt;
    }
}