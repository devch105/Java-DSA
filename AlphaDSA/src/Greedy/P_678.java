package Greedy;

public class P_678 {
    public static void main(String[] args) {
        String s = "((*)))";

        System.out.println("Check Valid : " + checkValidString(s));
        System.out.println("Check Valid Iterative : " + checkIterative(s));
    }

    public static boolean checkValidString(String s) {
        return checkRecursion(s, 0, 0);
    }

    public static boolean checkIterative(String s) {
        int minOpen = 0;
        int maxOpen = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else { // c == '*'
                minOpen--;
                maxOpen++;
            }

            if (maxOpen < 0) {
                return false;
            }
        }

        return minOpen <= 0 && 0 <= maxOpen;
    }

  

    public static boolean checkRecursion(String s, int i, int open) {
        if (i == s.length()) {
            return open == 0;
        }

        if (s.charAt(i) == '(') {
            return checkRecursion(s, i + 1, open + 1);
        } else if (s.charAt(i) == ')') {
            if (open == 0) {
                return false;
            }
            return checkRecursion(s, i + 1, open - 1);
        } else {
            return checkRecursion(s, i + 1, open + 1) || checkRecursion(s, i + 1, open - 1)
                    || checkRecursion(s, i + 1, open);
        }
    }
}
