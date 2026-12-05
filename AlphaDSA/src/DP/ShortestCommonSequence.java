package DP;

public class ShortestCommonSequence {
    public static void main(String[] args) {
        String s1 = "abac";
        String s2 = "cab";

        System.out.println("Answer : " + shortestCommonSequence(s1, s2));
    }

    public static String shortestCommonSequence(String s1, String s2 ){
        int n = s1.length();
        int m = s2.length();

        int dp[][] = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char c1 = s1.charAt(i - 1);
                char c2 = s2.charAt(j - 1);
                if (c1 == c2) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = n, j = m;

        while (i > 0 && j > 0) {
            char c1 = s1.charAt(i - 1);
            char c2 = s2.charAt(j - 1);

            if (c1 == c2) {
                sb.append(c1);
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                sb.append(c1);
                i--;
            } else {
                sb.append(c2);
                j--;
            }
        }

        while (i>0) {
            char c1 = s1.charAt(i-1);
            sb.append(c1);
            i--;
        }
        while(j>0){
            char c2 = s2.charAt(j-1);
            sb.append(c2);
            j--;  
        }

        return  sb.reverse().toString();
    }

}
