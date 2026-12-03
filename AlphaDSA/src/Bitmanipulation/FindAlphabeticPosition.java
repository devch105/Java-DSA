package Bitmanipulation;

public class FindAlphabeticPosition {
    public static void main(String[] args) {
        char ch = 'C';
        int position = findAlphabeticPosition(ch);
        System.out.println("The position of '" + ch + "' in the alphabet is: " + position);
    }

    public static int findAlphabeticPosition(char ch){
        return  (ch & 31);
    }
}
