class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int[] a : dp) Arrays.fill(a, -1);
        solve(m, n, 0, 0, dp);
        //for(int[] a : dp) System.out.println(Arrays.toString(a));
        return dp[0][0];
    }
    public int solve(int row, int col, int r, int c, int[][] dp){
        if(row == r || col == c || r < 0 || c < 0 ) return 0;
        if(r == row - 1 || c == col - 1) return dp[r][c] = 1;
        if(dp[r][c] != -1) return dp[r][c];
        return dp[r][c] =  solve(row, col, r+1, c, dp) + solve(row, col, r, c+1, dp); 
    }
}