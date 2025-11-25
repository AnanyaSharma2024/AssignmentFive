package assignmentFive;

import java.util.Scanner;

public class stringsStringCompression {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        String result = "";
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                result = result + str.charAt(i - 1);
                if (count > 1) {
                    result = result + count;
                }
                count = 1;
            }
        }

        // Handle last character (this part should be OUTSIDE the loop)
        result = result + str.charAt(str.length() - 1);
        if (count > 1) {
            result = result + count;
        }

        System.out.println(result);
    }
}
