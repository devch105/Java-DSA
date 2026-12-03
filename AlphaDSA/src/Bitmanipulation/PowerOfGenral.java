package Bitmanipulation;

public class PowerOfGenral {
    public static void main(String[] args) {
        int n = 256;
        System.out.println(n + " is power of 2: " + isPowerOfTwo(n));
        System.out.println(n + " is power of 3: " + isPowerOfThree(n));
        System.out.println(n + " is power of 4: " + isPowerOfFour(n));
        System.out.println(n + " is power of 8: " + isPowerOfEight(n));
        System.out.println(n + " is power of 16: " + isPowerOfSixteen(n));

    }

    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) {
            return false;
        }
        return (n & (n - 1)) == 0;
    }

    public static boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }

        boolean powerOfTwo = isPowerOfTwo(n);
        return powerOfTwo && (n % 3 == 1);
    }

    public static boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }



    public static boolean isPowerOfEight(int n) {
        if (n <= 0) {
            return false;
        }
        boolean powerOfTwo = isPowerOfTwo(n);
        return powerOfTwo && (n % 7 == 1);
    }


    public static boolean isPowerOfSixteen(int n){
        if (n <= 0) {
            return false;
        }
        boolean powerOfTwo = isPowerOfTwo(n);
        return powerOfTwo && (n % 15 == 1);
    }
}
