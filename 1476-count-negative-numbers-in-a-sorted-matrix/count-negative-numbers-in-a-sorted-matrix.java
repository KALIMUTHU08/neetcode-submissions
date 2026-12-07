class Solution {
    public int countNegatives(int[][] grid) {
        int ans =0;
        int total = 0;
        for(int i = 0;i < grid.length;i++){
            int l = 0;
            int r = grid[i].length-1;
            int n = grid[i].length;
            while(l<=r){
                 int mid = (l+r)/2;
                if(grid[i][mid]<0){
                    r = mid-1;
                }
                else{
                    l=mid+1;
                }
            }
            ans = n-l;
            total=total+ans;
        }
        return total;
    }
}