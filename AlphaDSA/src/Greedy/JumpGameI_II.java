package Greedy;

public class JumpGameI_II {
    public static void main(String[] args) {
        
        int jump[] = {2,3,1,1,4};
        System.out.println("Can Jump: " + canJump(jump));
        System.out.println("Minimum Jumps: " + jump(jump));

    }

   // Jump Game I
      public static  boolean canJump(int[] nums) {
        int maxIndex =0;

        for(int i=0; i<nums.length; i++){
            if(i>maxIndex){
                return false;
            }
            maxIndex = Math.max(maxIndex, i+nums[i]);
        }
        return true;
    }



    // Jump Game II
    public static  int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for(int i=0; i<nums.length-1; i++){
            farthest = Math.max(farthest, i+nums[i]);

            if(i==currentEnd){
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}
