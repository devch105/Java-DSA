package Greedy;

public class FindMinimumNumberOfCoins {
    public static void main(String[] args) {
        int[] coins = { 1, 2, 5, 10, 20, 50, 100, 200, 500 };
        int amount = 70;
        System.out.println("Minimum number of coins required: " + findMinimumNumberOfCoins(coins, amount));
    }

    public static int findMinimumNumberOfCoins(int[] coins, int amount) {
        int coinCount = 0;

        for (int i = coins.length - 1; i >= 0; i--) {
            while (amount >= coins[i]) {
                amount -= coins[i];
                coinCount++;
            }
        }
        return coinCount;
    }
}
