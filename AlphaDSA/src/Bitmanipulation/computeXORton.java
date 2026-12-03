package Bitmanipulation;

public class computeXORton {
    public static void main(String[] args) { 
        int n = 5;
        int xorResult = computeXOR(n);
        System.out.println("The XOR of all numbers from 1 to " + n + " is: " + xorResult);
    }

    public static int computeXOR(int n) {
        if (n == 0) return 0;
        if (n % 4 == 0) return n;
        if (n % 4 == 1) return 1;
        if (n % 4 == 2) return n + 1;
        return 0;
    }
}
