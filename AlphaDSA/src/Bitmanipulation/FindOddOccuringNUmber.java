package Bitmanipulation;

public class FindOddOccuringNUmber {
    public static void main(String[] args) {
        int[] arr = {4,2,2,1,5,6,7,5,6,7,4};
        int oddOccurringNumber = findOddOccurringNumber(arr);
        System.out.println("The number that occurs odd number of times is: " + oddOccurringNumber);
    }

    public static int findOddOccurringNumber(int[] arr) {
       int mask =0;
       for(int x : arr){
        mask ^=x;
       }
         return mask;
    }
}
