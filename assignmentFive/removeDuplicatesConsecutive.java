package assignmentFive;

import java.util.Scanner;

public class removeDuplicatesConsecutive {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        String result = "";

        // Always add the first character
        if (str.length() > 0) {
            result = result + str.charAt(0);
        }
        // Start from second character
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                result = result + str.charAt(i);
            }
        }

        System.out.println(result);
        // Your Code Here
    }
}
