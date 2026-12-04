package DP;

import java.util.Arrays;

public class P_322 {

    static int INF;

    public static void main(String[] args) {
        int[] coins = { 1, 3, 7, 4 };
        int amount = 11;
        INF = amount + 31;
        System.out.println("Answer : " + coinChange(coins, amount));
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2);
        System.out.println("Answer Just checking : " + coinChangeMemo(coins, memo, amount));

    }

    public static int coinChangeMemo(int coins[], int memo[], int amount) {
        if (amount == 0) {
            return 0;
        }

        if (amount < 0) {
            return -1;
        }

        if (memo[amount] != -2) {
            return memo[amount];
        }

        int best = Integer.MAX_VALUE;

        for (int c : coins) {
            int choice = coinChangeMemo(coins, memo, amount - c);
            if (choice >= 0)
                best = Math.min(best, choice + 1);
        }
        memo[amount] = best == Integer.MAX_VALUE ? -1 : best;
        return memo[amount];
    }

    public static int solve(int coins[], int amount, int i, int target, int dp[][]) {
        if (target == 0) {
            return 0;
        }
        if (i >= coins.length) {
            return INF;
        }

        if (dp[i][target] != -1) {
            return dp[i][target];
        }

        if (coins[i] <= target) {
            int pick = 1 + solve(coins, amount, i, target - coins[i], dp);
            int notPick = solve(coins, amount, i + 1, target, dp);
            return dp[i][target] = Math.min(pick, notPick);
        } else {
            return dp[i][target] = solve(coins, amount, i + 1, target, dp);
        }
    }

    public static int coinChange(int[] coins, int amount) {
       int  best [] =new int[amount +1];
       Arrays.fill(best,INF);
       best[0]=0;
       for(int a=1; a<=amount; a++){
        for(int c: coins){
            if(c<=a){
                best[a]=Math.min(best[a], 1+best[a-c]);
            }
        }
       }
       return best[amount] == INF ? -1 : best[amount];
    }

}
