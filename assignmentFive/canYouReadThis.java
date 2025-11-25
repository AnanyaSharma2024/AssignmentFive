package assignmentFive;
import java.util.*;
public class canYouReadThis {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();

        String word = ""; // Temporary word holder

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // If uppercase and not first character, start a new word
            if (Character.isUpperCase(ch) && word.length() > 0) {
                System.out.println(word); // Print previous word
                word = ""; // Reset for new word
            }

            // Add current character to current word
            word = word + ch;
        }

        // Print last word
        if (word.length() > 0) {
            System.out.println(word);
        }
    }
}
