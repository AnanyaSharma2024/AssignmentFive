package assignmentFive;

import java.util.Scanner;

public class playingWithGoodString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int maxLen = 0;     // longest good substring length
        int currLen = 0;    // current continuous vowels length

        // function to check vowel
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // check if vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                currLen++;                 // increase current length
                maxLen = Math.max(maxLen, currLen);  // update answer
            } 
            else {
                currLen = 0;               // reset when consonant found
            }
        }

        System.out.println(maxLen);
    }
}
