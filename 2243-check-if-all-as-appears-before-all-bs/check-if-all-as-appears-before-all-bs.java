class Solution {
    public boolean checkString(String s) {
        char[] a = s.toCharArray();
        char[] b =s.toCharArray();
        int n = a.length;
        Arrays.sort(a);
        for(int i = 0;i<n;i++){
            if(a[i]!=b[i])return false;
        }
        return true;
    }
}