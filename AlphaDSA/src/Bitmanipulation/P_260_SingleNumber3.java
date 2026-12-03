package Bitmanipulation;

public class P_260_SingleNumber3 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 2, 5};
        int[] result = singleNumber(nums);
        System.out.println("The two single numbers are: " + result[0] + " and " + result[1]);
    }
    public static int[] singleNumber(int[] nums) {
        int result = 0;
        for (int i : nums) {
            result ^= i;
        }

        // Isolate the rightmost set bit (same as result & ~(result - 1))
        int mask = result & -result;

        int x = 0;
        for (int num : nums) {
            // Use != 0 instead of > 0 to handle the 32nd sign bit
            if ((num & mask) != 0) {
                x ^= num;
            }
        }
        
        int y = result ^ x;
        return new int[] {x, y};
    }
}
