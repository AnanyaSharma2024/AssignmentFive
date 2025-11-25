package assignmentFive;
import java.util.*;
public class oddEvenCharTwo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(transform(s));
    }

    static String transform(String s) {
        String result = "";   // empty string

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (i % 2 == 0) {
                // even index -> next ASCII
                result = result + (char)(c + 1);
            } else {
                // odd index -> previous ASCII
                result = result + (char)(c - 1);
            }
        }

        return result;
    }
}
