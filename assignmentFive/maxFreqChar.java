package assignmentFive;

import java.util.Scanner;

public class maxFreqChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // input lene ke liye
        String s = sc.nextLine();              // user se string input li

        int maxCount = 0;      // maximum frequency store karne ke liye
        char maxChar = ' ';    // maximum frequency wale character ke liye

        // Pehla loop: har character par chalega
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);  // current character
            int count = 0;                // count initialize
            // Dusra loop: pura string check karega
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == current) {  // agar same char milta hai
                    count++;                   // count badha do
                }
            }
            // Agar ab tak ka maxCount isse chhota hai to update karo
            if (count > maxCount) {
                maxCount = count;
                maxChar = current;
            }
        }
        // Output: sabse zyada baar aane wala character
        System.out.println(maxChar);
    }
}