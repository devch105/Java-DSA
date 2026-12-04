package DP;

import java.util.Arrays;
import java.util.HashMap;

public class P_213 {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 2, 1, 5, 2 };


        System.out.println("Answer : " + robMemo(arr));

        int first = tab(arr, arr.length - 2);
        int second = tab(arr, arr.length - 1);
        System.out.println("Tabulation : " + Math.max(first, second));
    }

    public static int memo(int i, int x, int arr[], HashMap<Integer, Integer> map) {
        if (i > x) {
            return 0;
        }
        if (map.containsKey(i)) {
            return map.get(i);
        }

        int pick = arr[i] + memo(i + 2, x, arr, map);
        int miss = memo(i + 1, x, arr, map);

        map.put(i, Math.max(pick, miss));
        return map.get(i);
    }

    public static int robMemo(int[] arr) {
        int dp[] = new int[arr.length];
        Arrays.fill(dp, -1);
        int first = solve(0, arr.length - 2, arr, dp);
        Arrays.fill(dp, -1);
        int second = solve(1, arr.length - 1, arr, dp);
        return Math.max(first, second);
    }

    public static int tab(int arr[], int end) {
        int dp[] = new int[arr.length];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);
        for (int i = 2; i <= end; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + arr[i]);
        }
        return dp[end - 1];
    }

    public static int solve(int i, int x, int nums[], int dp[]) {
        if (i > x) {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }
        int ans1 = nums[i] + solve(i + 2, x, nums, dp);
        int ans2 = solve(i + 1, x, nums, dp);

        dp[i] = Math.max(ans1, ans2);
        return dp[i];
    }
}
