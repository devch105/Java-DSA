package DP;

import java.util.Arrays;

public class P_122_BuyAndSell2 {

    public static void main(String[] args) {
        int arr[] = { 7, 1, 5, 3, 6, 4 };
        // System.out.println("Answer : " + maxProfit(arr));
        maxProfit(arr);
    }

    static int counter = 0;
 
  public static void maxProfit(int nums[]) {

    counter = 0;
    System.out.println("Normal Recursion: " +
        rec(0, true, nums, nums.length));

    System.out.println("Recursive calls: " + counter);

    counter = 0;

    int[][] dp = new int[nums.length][2];

    for (int[] row : dp) {
        Arrays.fill(row, -1);
    }

    System.out.println("Memoization: " +
        recOpt(0, true, nums, nums.length, dp));

    System.out.println("DP calls: " + counter);
}

    public static int rec(int indx, boolean buy, int nums[], int n) {
        System.out.println("counter : " + counter++);
        if (indx == n) {
            return 0;
        }

        int profit;

        if (buy) {
            int take = -nums[indx] + rec(indx + 1, false, nums, n);
            int notTake = rec(indx + 1, false, nums, n);

            profit = Math.max(take, notTake);
        } else {
            int sell = nums[indx] + rec(indx + 1, true, nums, n);
            int notSell = rec(indx + 1, false, nums, n);

            profit = Math.max(sell, notSell);
        }

        return profit;
    }


public static int recOpt(int indx, boolean buy, int nums[],
                         int n, int dp[][]) {

    System.out.println("Counter in DP : " + counter++);

    if (indx == n) {
        return 0;
    }

    int state = buy ? 1 : 0;

    if (dp[indx][state] != -1) {
        return dp[indx][state];
    }

    int profit;

    if (buy) {
        int take = -nums[indx] +
                   recOpt(indx + 1, false, nums, n, dp);

        int notTake =
                   recOpt(indx + 1, true, nums, n, dp);

        profit = Math.max(take, notTake);

    } else {
        int sell = nums[indx] +
                   recOpt(indx + 1, true, nums, n, dp);

        int notSell =
                   recOpt(indx + 1, false, nums, n, dp);

        profit = Math.max(sell, notSell);
    }

    return dp[indx][state] = profit;
}


}
