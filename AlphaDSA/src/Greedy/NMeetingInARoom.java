package Greedy;

import java.util.ArrayList;
import java.util.Arrays;

public class NMeetingInARoom {
    public static void main(String[] args) {
        int start[] = { 0, 3, 1, 5, 5, 8 };
        int end[] = { 5, 4, 2, 9, 7, 10 };
        int n = start.length;
        System.out.println("Answer : " + maxMeetings(start, end, n));
    }

    public static int maxMeetings(int start[], int end[], int n) {
        int[][] meetings = new int[n][3];
        for (int i = 0; i < n; i++) {
            meetings[i][0] = i + 1; // Meeting ID
            meetings[i][1] = start[i]; // Start time
            meetings[i][2] = end[i]; // End time
        }

        Arrays.sort(meetings, (a, b) -> a[2] - b[2]);
        ArrayList<String> ans = new ArrayList<>();
        ans.add("Meeting " + meetings[0][0] + " (Start: " + meetings[0][1] + ", End: " + meetings[0][2] + ")");
        int count = 1;
        int lastEnd = meetings[0][2];
        for (int i = 1; i < n; i++) {
            int currStart = meetings[i][1];

            if (currStart >= lastEnd) {
                count++;
                lastEnd = meetings[i][2];
                ans.add("Meeting " + meetings[i][0] + " (Start: " + meetings[i][1] + ", End: " + meetings[i][2] + ")");
            }
        }

        System.out.println("Selected Meetings:");
        for (String meeting : ans) {
            System.out.println(meeting);
        }
        return count;
    }
}
