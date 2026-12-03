package Bitmanipulation;

public class FindPositionOfRightMostSetBit {
    public static void main(String[] args) {
        int n = 12;
        System.out.println("Position of right most set bit in " + n + " is: " + findPositionOfRightMostSetBit(n));
    }

    private static String findPositionOfRightMostSetBit(int n) {
        // TODO Auto-generated method stub
       
        int position = (n == 0) ? 0 : Integer.numberOfTrailingZeros(n) + 1;
        return String.valueOf(position);
    }
}
