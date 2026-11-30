package DP;

public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {

        String s = "aabbcdeeffgd";
        int freq[] = new int[26];

        for(char ch : s.toCharArray()){
              freq[ch-'a']++;
        }
        int index =-1;
       
        for(int i=0; i<s.length(); i++){
            if(freq[s.charAt(i)-'a']== 1){
                index =i;
                break;
            }
        }

        System.out.println("Answer : "+s.charAt(index));
    }
}
