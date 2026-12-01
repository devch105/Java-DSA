package Greedy;

public class P_678 {
    public static void main(String[] args) {
        String s = "(((*))";

        System.out.println("Check Valid : " + checkValidString(s));
    }

    public static boolean checkValidString(String s) {
        return check(s, 0, 0);
    }

    public static boolean check(String s, int i, int open) {
        if (i == s.length()) {
            return open == 0;
        }

        if (s.charAt(i) == '(') {
            return check(s, i + 1, open + 1);
        } else if (s.charAt(i) == ')') {
            if (open == 0) {
                return false;
            }
            return check(s, i + 1, open - 1);
        } else {
            return check(s, i + 1, open + 1) || check(s, i + 1, open - 1) || check(s, i + 1, open);
        }
    }
}
