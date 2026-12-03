package Bitmanipulation;

public class clearIthBit {

    public static void main(String[] args) {
        int n = 13;
        int k = 4;
        System.out.println("Result: " + clearIthBit(n, k));
    }

    private static String clearIthBit(int n, int k) {
        int mask = 1<<(k-1);
        mask = ~mask;
        return String.valueOf(n & mask);
    }

}
