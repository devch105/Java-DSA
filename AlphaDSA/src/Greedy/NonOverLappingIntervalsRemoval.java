package Greedy;

import java.util.Arrays;

public class NonOverLappingIntervalsRemoval {

    public static void main(String[] args) {
        int[][] intervals = new int[][] { { 1, 100 }, { 11, 22 }, { 1, 11 }, { 2, 12 } };
        int ans = eraseOverlapIntervals(intervals);
        System.out.println("Minimum number of intervals to remove : " + ans);
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            int currStart = intervals[i][0];

            if (currStart < prevEnd) {
                count++;
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return count;
    }

}
