package Bitmanipulation;

public class CaseConversion {
    public static void main(String[] args) {
        char lowerCaseChar = 'a';
        char upperCaseChar = 'A';

        // Convert lowercase to uppercase
        upperToLowerCase(upperCaseChar);
        lowerToUpperCase(lowerCaseChar);

        // Toggle case
        toggleCase(lowerCaseChar);

    }

    public static void upperToLowerCase(char c){
        System.out.println((char) (c | ' '));
    }

    public static void lowerToUpperCase(char c){
        System.out.println((char) (c & '_'));
    }

    public static void toggleCase(char c){
        System.out.println((char) (c ^ ' '));
    }
}
