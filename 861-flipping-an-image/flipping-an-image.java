class Solution {
    public int[][] flipAndInvertImage(int[][] a) {
        int n = a.length;
        for(int i = 0;i<n;i++){
            int l = 0 , r = n-1;
            while(l<=r){
                int temp = a[i][l];
                a[i][l] = 1-a[i][r];
                a[i][r] = 1-temp;
                r--;
                l++;
            }
        }
    
        return a;
    }
}