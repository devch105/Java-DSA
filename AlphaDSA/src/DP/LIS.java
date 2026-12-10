package DP;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LIS {
    public static void main(String[] args) {
        int arr[] = { 50, 3, 10, 7, 40, 80 };
        System.out.println("Memo : " + lis(arr));

         System.out.println("Rec : "+recursion(arr, 0, -1));

         System.out.println("new tab: "+newTab(arr));
    }

    public static int lis(int arr[]) {
       int n = arr.length;
       int dp[][] = new int[n][n+1];

       for(int temp[] : dp){
          Arrays.fill(temp,-1);
       }

       return solve(arr, 0,-1,dp);
        
    }

    private static int solve(int[] arr, int indx, int prev, int[][] dp) {
       if(indx >= arr.length){return 0;}

       if(dp[indx][prev+1] !=-1){
        return dp[indx][prev+1];
       }

       int len = solve(arr, indx+1, prev, dp);

       if(prev == -1  || arr[indx] > arr[prev]){
        len = Math.max(len , 1 + solve(arr, indx+1, indx, dp));
        System.out.print("-> "+arr[indx]);
       }

       return dp[indx][prev+1] = len;
    }

    public static int recursion(int nums[] , int i, int prev){
        if(i==nums.length){
            return  0;
        }   

        if(prev!=-1 && nums[i]<=nums[prev]){
            return recursion(nums, i+1, prev);
        }
        else{
            int take =  1 + recursion(nums, i+1, i);
            int skip =  recursion(nums, i+1, prev);
            return Math.max(take,skip);
        }

    }




    


    public static int newTab(int arr[]){
        int dp[] = new int[arr.length];
        Arrays.fill(dp,1);

        int maxLen = 1;
        for(int i=1; i<arr.length; i++){
            for(int j =0; j<i; j++ ){

                if(arr[j]<arr[i]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
            maxLen = Math.max(dp[i],maxLen);
        }
        return maxLen;
    }

    public static int Tab(int arr[], int temp[]) {
        int dp[][] = new int[arr.length + 1][temp.length + 1];

        for (int i = 1; i < arr.length + 1; i++) {
            for (int j = 1; j < temp.length + 1; j++) {
                if (arr[i - 1] == temp[j - 1]) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    int ans1 = dp[i - 1][j];
                    int ans2 = dp[i][j - 1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[arr.length][temp.length];
    }
}
