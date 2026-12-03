package Bitmanipulation;

public class RemoveLastSetBit {
    public static void main(String[] args) {
        int n = 13;
        System.out.println("Result: " + removeLastSetBit(n));
    }

    private static int removeLastSetBit(int n) {
        // TODO Auto-generated method stub
        return n&n-1;
    }
}
