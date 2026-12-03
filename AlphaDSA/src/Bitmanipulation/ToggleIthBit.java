package Bitmanipulation;

public class ToggleIthBit {
    public static void main(String[] args) {
        int n=15;
        int i =3;

        int mask = 1<<(i-1);
        int result = n ^ mask;
        System.out.println("Original number: " + n);
        System.out.println("Number after toggling " + i + "th bit: " + result);
    }
}
