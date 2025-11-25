package assignmentFive;

import java.util.Scanner;

public class kartikBhaiyaAndStrings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        String s = sc.next();

        int n = s.length();
        int maxLen = 0;

        // BRUTE FORCE O(N^2)
        for (int i = 0; i < n; i++) {

            int changeToA = 0; // number of chars != 'a'
            int changeToB = 0; // number of chars != 'b'

            for (int j = i; j < n; j++) {

                // For making substring all 'a'
                if (s.charAt(j) != 'a')
                    changeToA++;

                // For making substring all 'b'
                if (s.charAt(j) != 'b')
                    changeToB++;

                // Check if either target is allowed
                if (changeToA <= k || changeToB <= k) {
                    maxLen = Math.max(maxLen, j - i + 1);
                } else {
                    // No need to go further - as j increases, changes will only increase
                    break;
                }
            }
        }

        System.out.println(maxLen);
    }
}
