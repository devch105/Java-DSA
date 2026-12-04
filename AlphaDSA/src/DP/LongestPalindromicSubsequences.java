package DP;

import java.util.Arrays;

public class LongestPalindromicSubsequences {
    public static void main(String[] args) {
        String str = "abcbadac";
        int n = str.length();
        System.out.println(LPS(str, n));
    }

    public static int LPS(String str, int n) {
        String rev = new StringBuilder(str).reverse().toString();
        int l1 = str.length();
        int l2 = rev.length();
        int dp[][] = new int[l1 + 1][l2 + 1];
        for (int arr[] : dp) {
            Arrays.fill(arr, -1);
        }
        return LCS(str, rev, l1-1, l2-1, dp);
    }

    public static int LCS(String s1, String s2, int n, int m, int dp[][]) {
        if (n < 0 || m < 0) {
            return 0;
        }
        if (dp[n][m] != -1) {
            return dp[n][m];
        }

        char c1 = s1.charAt(n);
        char c2 = s2.charAt(m);

        if (c1 == c2) {
            int opr = 1 + LCS(s1, s2, n - 1, m - 1, dp);
            return dp[n][m] = opr;
        } else {
            int include = LCS(s1, s2, n - 1, m, dp);
            int exclude = LCS(s1, s2, n, m - 1, dp);
            return dp[n][m] = Math.max(include, exclude);
        }
    }

}
