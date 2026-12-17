class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] ans = new int[n*m];
        int k = 0;
        for(int d = 0;d<m+n-1;d++){
            if(d%2==0){
                int i = Math.min(d,m-1);
                int j = d-i;
                while(i>=0&&j<n){
                    ans[k++]=mat[i][j];
                    i--;
                    j++;
                }
            }
            else{
                int j = Math.min(d,n-1);
                int i = d-j;
                while(i<m&&j>=0){
                    ans[k++]=mat[i][j];
                    j--;
                    i++;
                }
            }
        }
        return ans;
    }
}