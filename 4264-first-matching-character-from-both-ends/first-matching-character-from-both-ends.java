class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char[] a=s.toCharArray();
        int ans = -1;
        if(n%2!=0) ans=n/2;
        int l = 0, r = n-1;
        while(l<r){
            if(a[l]==a[r]){
                ans = l;
                break;
            }
            l++;
            r--;
        }
        return ans;
    }
}