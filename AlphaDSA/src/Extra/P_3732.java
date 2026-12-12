package Extra;

import java.util.Arrays;

public class P_3732 {
    public static void main(String[] args) {
        int nums[] = { -5, 7, 0 };
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                nums[i] *= -1;
            }
        }

        Arrays.sort(nums);
        int n = nums.length;
        int result = nums[n - 1] * nums[n - 2] * 100000;
        System.out.println("Answer : " + result);

    }
}
