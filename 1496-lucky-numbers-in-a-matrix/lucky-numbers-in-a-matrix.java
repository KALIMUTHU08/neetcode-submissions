class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int rowMin = Integer.MIN_VALUE;
        int colMax = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            for(int j = 0; j < m; j++) {
                min = Math.min(min, matrix[i][j]);
            }
            rowMin = Math.max(rowMin, min);
        }
        for(int j = 0; j < m; j++) {
            int max = Integer.MIN_VALUE;
            for(int i = 0; i < n; i++) {
                max = Math.max(max, matrix[i][j]);
            }
            colMax = Math.min(colMax, max);
        }
        List<Integer> ls = new ArrayList<>();
        if(rowMin == colMax) {
            ls.add(rowMin);
        }
        return ls;
    }
}