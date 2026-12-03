package Bitmanipulation;

public class IsIthBitSet {
    public static void main(String[] args) {

        int n = 13;
        int k = 3;
        System.out.println("Is " + k + "th bit set in " + n + "?");
        isIthBitSet(n, k);
    }

    public static void isIthBitSet(int n , int k){
        int mast = 1<<(k-1);
        if((n & mast) != 0){
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
