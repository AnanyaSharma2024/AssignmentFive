package assignmentFive;

import java.util.Scanner;

public class toggleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String ans = "";   // normal String

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ans = ans + (char)(ch - 'a' + 'A');   // lower → upper
            } else {
                ans = ans + (char)(ch - 'A' + 'a');   // upper → lower
            }
        }

        System.out.println(ans);
    }
}
