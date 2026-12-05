package DP;

import java.util.Arrays;

public class DistinctSubsequence {
    public static void main(String[] args) {
        String s1 = "bagbgbag";
        String s2 = "bag";

        System.out.println("Answer : " + numDistinct(s1, s2));
    }

    public static int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        int dp[][] = new int[n][m];

        for (int arr[] : dp) {
            Arrays.fill(arr, -1);
        }

        return func(s, t, n - 1, m - 1, dp);
    }

    public static int func(String s, String t, int i, int j, int dp[][]) {

        if (j < 0)
            return 1;
        if (i < 0)
            return 0;

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        char c1 = s.charAt(i);
        char c2 = t.charAt(j);

        if (c1 == c2) {

            int next = func(s, t, i - 1, j - 1, dp);

            int research = func(s, t, i - 1, j, dp);

            return dp[i][j] = next + research;

        } else {

            int include = func(s, t, i - 1, j, dp);

            return dp[i][j] = include;
        }
    }


     public int numDistinctTab(String s, String t) {

        int n = s.length();
        int m = t.length();

        int dp[][] = new int[n+1][m+1];

        // Base cases
        for(int i = 0; i <= n; i++){
            dp[i][0] = 1;
        }

        for(int i = 1; i <= n; i++){

            for(int j = 1; j <= m; j++){

                if(s.charAt(i-1) == t.charAt(j-1)){

                    int take = dp[i-1][j-1];
                    int skip = dp[i-1][j];

                    dp[i][j] = take + skip;

                }else{

                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[n][m];
    }
}
