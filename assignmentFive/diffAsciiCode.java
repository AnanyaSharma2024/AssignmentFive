package assignmentFive;
import java.util.*;


public class diffAsciiCode {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Input string
        String s = sc.nextLine();

        System.out.println(insertDiff(s));
    }

    static String insertDiff(String s) {

        // Final result string
        String res = "";

        // Loop till second last character
        for (int i = 0; i < s.length() - 1; i++) {

            // Current character
            char c1 = s.charAt(i);

            // Next character
            char c2 = s.charAt(i + 1);

            // ASCII difference (next - current)
            int diff = c2 - c1;

            // Add current character + its diff with next character
            res = res + c1 + diff;
        }

        // Add the last character (because it has no next character)
        res = res + s.charAt(s.length() - 1);

        // Return final string
        return res;
    }
}
