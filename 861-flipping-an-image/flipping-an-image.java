class Solution {
    public int[][] flipAndInvertImage(int[][] a) {
        int n = a.length;
        for(int i = 0;i<n;i++){
            int l = 0 , r = n-1;
            while(l<r){
                int temp = a[i][r];
                a[i][r] = a[i][l];
                a[i][l] = temp;
                r--;
                l++;
            }
        }
        for(int i = 0;i<n;i++){
            for(int j = 0;j<a.length;j++){
                if(a[i][j]==1) a[i][j]=0;
                else a[i][j]=1;
            }
        }
        return a;
    }
}