class Solution {
    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];

        // First row ko 1 se fill karo
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        // First column ko 1 se fill karo
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        // Remaining cells calculate karo
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];

            }
        }

        return dp[m - 1][n - 1];
    }
}
