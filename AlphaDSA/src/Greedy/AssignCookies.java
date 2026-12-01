package Greedy;

import java.util.Arrays;

public class AssignCookies {

    public static void main(String[] args) {
        int[] children = { 1, 2, 3 };
        int[] cookies = { 1, 1 };
        AssignCookies ac = new AssignCookies();
        System.out.println(ac.findContentChildren(children, cookies));
    }

    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i = 0;
        for (int j = 0; i < g.length && j < s.length; j++) {
            if (g[i] <= s[j]) {
                i++;
            }
        }
        return i;
    }
}