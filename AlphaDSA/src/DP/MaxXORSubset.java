package DP;

public class MaxXORSubset {

    public static void main(String[] args) {

        int arr[] = { 1, 2, 4, 8, 3, 5 };

        System.out.println(maxXOR(arr));
    }

    public static int maxXOR(int[] arr) {

        int n = arr.length;
        int limit = n / 2;

        // Maximum possible XOR range
        int maxXor = 0;

        for (int num : arr) {
            maxXor |= num;
        }

        // DP initialization
        boolean[][] dp = new boolean[limit + 1][maxXor + 1];

        dp[0][0] = true;

        // Process every element
        for (int num : arr) {

            // Iterate backwards
            for (int count = limit - 1; count >= 0; count--) {

                for (int xor = 0; xor <= maxXor; xor++) {

                    if (dp[count][xor]) {

                        int newXor = xor ^ num;

                        dp[count + 1][newXor] = true;
                    }
                }
            }
        }

        // Find maximum XOR
        int ans = 0;

        for (int count = 0; count <= limit; count++) {

            for (int xor = 0; xor <= maxXor; xor++) {

                if (dp[count][xor]) {
                    ans = Math.max(ans, xor);
                }
            }
        }

        return ans;
    }
}