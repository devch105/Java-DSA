package Greedy;

public class HighestProduct {
    public static void main(String[] args) {
        int arr[] = { 0,-1,3,100,70,50 };
        System.out.println("Answer : " + Answer(arr));
    }

  public static long Answer(int arr[]) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max3 = max2;
                max2 = num;          // Fix 1: Assign num, not max1
            } else if (num > max3) { // Fix 2: Only update if num > max3
                max3 = num;
            }

            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) { // Fix 3: Check num < min2 and update min2
                min2 = num;
            }
        }

        long prod1 = (long) max1 * max2 * max3;
        long prod2 = (long) min1 * min2 * max1;

        return Math.max(prod1, prod2); // Fix 4: Keep as long until maxp3 casts to int
    }

}
