package DP;

public class Falling_Minimum_Path_Sum {

    static int INF = (int) 1e9;
    public static void main(String[] args) {
        int arr [][] = {
                {2,1,3},
                {6,5,4},
                {7,8,9}
        };

        System.out.println("Answer : "+minFallingPathSum(arr));
    }

    public static int minFallingPathSum(int grid[][]){
        int n = grid.length;
        int m = grid[0].length;
        int dp[][] = new int[n+1][m+1];
        int ans = INF;
       for(int j=0; j<m; j++){
            ans = Math.min(ans, func(grid, n-1, j, dp));
        }
        return ans;
    }


    public static int funcTab(int grid[][]){
        
        int n = grid.length;
        int m = grid[0].length;

        int[][] dp = new int[n][m];

        // Base case
        for(int j = 0; j < m; j++){
            dp[0][j] = grid[0][j];
        }

        // Fill remaining states
        for(int i = 1; i < n; i++){

            for(int j = 0; j < m; j++){

                int up = dp[i-1][j];

                int left = Integer.MAX_VALUE;
                int right = Integer.MAX_VALUE;

                if(j > 0){
                    left = dp[i-1][j-1];
                }

                if(j < m-1){
                    right = dp[i-1][j+1];
                }

                dp[i][j] = grid[i][j] +
                        Math.min(up, Math.min(left, right));
            }
        }

        // Minimum value in last row
        int ans = Integer.MAX_VALUE;

        for(int j = 0; j < m; j++){
            ans = Math.min(ans, dp[n-1][j]);
        }

        return ans;
    }

    public static int func(int grid[][] , int i , int j , int dp[][]){
        if(i<0 || j<0 || j>=grid[0].length){
            return INF;
        }

        if(i==0){
            return grid[i][j];
        }

        if(dp[i][j]!=0){
            return dp[i][j];
        }

        int up = grid[i][j] + func(grid, i-1, j, dp);
        int left = grid[i][j] + func(grid, i-1, j-1, dp);
        int right = grid[i][j] + func(grid, i-1, j+1, dp);

        dp[i][j] = Math.min(up, Math.min(left, right));
        return dp[i][j];
    }
}
