package Greedy;

import java.util.Arrays;

public class JobSequencingProblem {
 
    public static void main(String[] args) {
        int [][] jobs = { { 1, 2, 100 }, { 2, 1, 19 }, { 3, 2, 27 }, { 4, 1, 25 }, { 5, 3, 15 } };
        System.out.println("Answer : " + Arrays.toString(JobScheduling(jobs)));
    }
    
      public static  int[] JobScheduling(int[][] Jobs) {
        //your code goes here
        Arrays.sort(Jobs , (a,b)-> b[2]-a[2]);

        int maxDeadLine = -1;
        for(int arr[] : Jobs){
            maxDeadLine = Math.max(maxDeadLine, arr[1]);
        }

        int count =0;
        int Profit =0;

        int freq[] = new int[maxDeadLine+1];
        Arrays.fill(freq, -1);

        for(int i=0; i<Jobs.length; i++){
            int jobId = Jobs[i][0];
            int currProfit = Jobs[i][2];
            int deadline = Jobs[i][1];

            for(int j=deadline; j>0; j--){
                if(freq[j] == -1){
                    freq[j] = jobId;
                    Profit+=currProfit;
                    count++;
                    break;
                }
            }
        }

        return new int[] {count,Profit};
    }
}