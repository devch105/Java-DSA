package DP;

import java.util.HashMap;

public class P_64_MinimumPathSumInGRID {

    static  int INF = (int) 1e9;
    
    public static void main(String[] args) {
        
        int arr [][] = {
               {1,2,3},
               {3,2,1},
               {10,2,1}
        };

        System.out.println("Answer : "+minimumPath(arr));
    }

    public static int minimumPath(int grid[][]){
        HashMap<String,Integer> map = new HashMap<>();
        System.out.println("-----------------------------------------------------------------");
        int dp[][] = new int[grid.length][grid[0].length];
        int n = grid.length;
        int m = grid[0].length;
        return func(grid, n-1, m-1, dp);
    }


    
    public static  int func(int grid[][] , int i , int j , int dp[][]){
        if(i<0 || j<0){
            return INF;
        }

        if(i==0 && j==0){
            return grid[i][j];
        }
        if(dp[i][j]!=0){
            return dp[i][j];
        }

        int up = grid[i][j] + func(grid, i-1, j, dp);
        int left = grid[i][j] + func(grid, i, j-1, dp);

        return dp[i][j] = Math.min(up, left);
    }

    public static  int solve(int grid[][] , int i , int j , HashMap<String,Integer> map){
       int n = grid.length;
       int m = grid[0].length;

       if(i==n-1 && j==m-1){
        return grid[i][j];
       }

       if(i>=n || j>=m){
        return INF;
       }

       String key = i+"-"+j;
       
       if(map.containsKey(key)){
        System.out.println("Key found : "+key);
        return map.get(key);
       }

       int down = solve(grid, i+1, j, map);

       System.out.println("|");
       System.out.println("^");
       System.out.println(down);
       int right = solve(grid, i, j+1, map);
       System.out.println("---> : "+right);

       int current = grid[i][j] + Math.min(right,down);

       System.out.println("key : "+key+" -> Curr : "+current);
       map.put(key, current);
       return  map.get(key);
    }
}
