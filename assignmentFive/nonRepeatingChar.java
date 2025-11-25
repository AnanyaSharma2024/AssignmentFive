package assignmentFive;

import java.util.Scanner;

public class nonRepeatingChar {
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();in.nextLine();
        while(t-- > 0){
            String s = in.nextLine();
            System.out.println(firstNonRepeating(s));
        }
    }
    static String firstNonRepeating(String s) {
        int[] freq = new int[256]; 
        //Count frequency (normal for loop)
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freq[c]++;
        }
        // Find first non-repeating
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c] == 1) {
                return String.valueOf(c);
            }
        }

        return "-1";

    }
}
