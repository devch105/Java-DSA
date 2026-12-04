package DP;

import java.util.Arrays;

public class UniquePaths {
    public static void main(String[] args) {
        int m = 3;
        int n = 7;
        uniquePaths(m, n);
    }

    public static void uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        
        System.out.println("Memoized Answer : " + memo(m - 1, n - 1, dp));
        System.out.println("Tabulation Answer : " + tabulation(m, n));
    }

    public static int memo(int m, int n, int dp[][]) {
        if (m == 0 || n == 0) {
            return 1;
        }
        if (dp[m][n] != 0) {
            return dp[m][n];
        }

        return dp[m][n] = memo(m, n - 1, dp) + memo(m - 1, n, dp);
    }

    public static int tabulation(int m, int n) {
        int dp[][] = new int[m][n];
        for (int arr[] : dp) {
            Arrays.fill(arr, 1);
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

}
