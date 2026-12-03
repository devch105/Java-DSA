package Bitmanipulation;

public class SetIthBitOfNumber {
    public static void main(String[] args) {
        
        int n = 13;
    int k =2;
    System.out.println("Result: " + setIthBit(n, k));

    }

    public static int setIthBit(int n , int k){
        int mast = 1<<(k-1);
        return (n | mast);
    }
}

