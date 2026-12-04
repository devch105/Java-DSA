package DP;

import java.util.Arrays;

public class P_198 {

    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 1 };
        int dp[] = new int[arr.length];
        Arrays.fill(dp, -1);

        int res = solve(0, arr, dp);
        System.out.println("Result : " + res);
        System.out.println("Result : " + tab(arr, arr.length));
    }

    public static int solve(int i, int arr[], int dp[]) {
        if (i >= arr.length) {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }

        int rob = arr[i] + solve(i + 2, arr, dp);
        int leave = solve(i + 1, arr, dp);

        dp[i] = Math.max(leave, rob);

        return dp[i];
    }

    public static int tab(int arr[], int end) {
        int dp[] = new int[arr.length];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);
        for (int i = 2; i < end; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + arr[i]);
        }
        return dp[end - 1];
    }
}
