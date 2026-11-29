class Solution {
    public int uniquePathsWithObstacles(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        if(arr[row-1][col-1] == 1 || arr[0][0] == 1) return 0;
        int[][] dp = new int[row][col];
        for(int[] fillDp : dp) Arrays.fill(fillDp , -1);
        countPaths(arr, row-1, col-1, dp);
        //for(int[] brr : dp)
        //System.out.println(Arrays.toString(brr));
        return dp[row-1][col-1];
    }

    public int countPaths(int[][] arr,int r, int c, int[][] dp){
        int row = arr.length;
        int col = arr[0].length;
        if(r == 0 && c == 0 ) return dp[r][c] = 1;
        if(row == r || r < 0 || col == c || c < 0 || arr[r][c] == 1) {
            return 0;
        }
        if(dp[r][c] != -1){
            return dp[r][c];
        }
        int top = countPaths(arr, r-1, c, dp);
        int left = countPaths(arr, r, c-1, dp);
        return dp[r][c] = top + left;        
    }
}