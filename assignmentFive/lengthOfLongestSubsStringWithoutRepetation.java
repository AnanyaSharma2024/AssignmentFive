package assignmentFive;

import java.util.Scanner;

public class lengthOfLongestSubsStringWithoutRepetation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int n = s.length();
        int maxLen = 0;

        // Generate all substrings
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                // Check if substring s[i..j] has all unique characters
                boolean[] freq = new boolean[256]; // ASCII
                boolean ok = true;

                for (int k = i; k <= j; k++) {
                    char ch = s.charAt(k);

                    if (freq[ch]) {     // already seen → not unique
                        ok = false;
                        break;
                    }
                    freq[ch] = true;
                }

                if (ok) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }

        System.out.println(maxLen);
    }
}