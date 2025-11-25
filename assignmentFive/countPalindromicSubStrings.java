package assignmentFive;

import java.util.Scanner;

public class countPalindromicSubStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int n = s.length();
        int count = 0;

        // Generate all substrings
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                // Check palindrome (inline)
                int l = i, r = j;
                boolean isPalin = true;

                while (l < r) {
                    if (s.charAt(l) != s.charAt(r)) {
                        isPalin = false;
                        break;
                    }
                    l++;
                    r--;
                }

                if (isPalin) count++;
            }
        }

        System.out.println(count);
    }
}
