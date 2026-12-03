package Bitmanipulation;

public class EvenOrOdd {
    public static void main(String[] args) {
        int num = 5;

        bitWiseEvenOrOdd(num);
        ShiftEvenOrOdd(num);
    }
    public static void  bitWiseEvenOrOdd(int num){
        if((num & 1) == 0){
            System.out.println(num + " is Even");
        }else{
            System.out.println(num + " is Odd");
        }
    }

    public static void ShiftEvenOrOdd(int num){
        if((num >> 1) << 1 == num){
            System.out.println(num + " is Even");
        }else{
            System.out.println(num + " is Odd");
        }
    }
}
