class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Regular pyramids (apex at top, growing downward)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (r == m - 1) {
                    dp[r][c] = 1;
                } else {
                    int left = (c - 1 >= 0) ? dp[r + 1][c - 1] : 0;
                    int mid = dp[r + 1][c];
                    int right = (c + 1 < n) ? dp[r + 1][c + 1] : 0;
                    dp[r][c] = 1 + Math.min(mid, Math.min(left, right));
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids (apex at bottom, growing upward)
        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    invDp[r][c] = 0;
                } else if (r == 0) {
                    invDp[r][c] = 1;
                } else {
                    int left = (c - 1 >= 0) ? invDp[r - 1][c - 1] : 0;
                    int mid = invDp[r - 1][c];
                    int right = (c + 1 < n) ? invDp[r - 1][c + 1] : 0;
                    invDp[r][c] = 1 + Math.min(mid, Math.min(left, right));
                    total += invDp[r][c] - 1;
                }
            }
        }

        return total;
    }
}