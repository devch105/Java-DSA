package DP;

import java.util.List;

public class Triangle_P_120 {
    public static void main(String[] args) {
        java.util.List<java.util.List<Integer>> triangle = new java.util.ArrayList<>(java.util.Arrays.asList(new java.util.ArrayList<Integer>(java.util.Arrays.asList(2)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(3, 4)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(6, 5, 7)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(4, 1, 8, 3))));
        System.out.println("Answer : " + minimumTotal(triangle));
    }

    public static int minimumTotal(List<List<Integer>> triangle){
        int n = triangle.size();
        int dp[] = new int[n+1];
        for(int row = n-1; row>=0; row--){
            for(int i=0; i<triangle.get(row).size(); i++){
                int min = Math.min(dp[i], dp[i+1]);
                int item = triangle.get(row).get(i);
                dp[i] = item + min;
                
            }
        }
        return dp[0];
    }
}
