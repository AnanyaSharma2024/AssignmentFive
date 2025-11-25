package assignmentFive;

import java.util.Scanner;

public class isPalindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        String result = "";

        // Reverse the string
        for (int i = str.length() - 1; i >= 0; i--) {
            result = result + str.charAt(i);
        }

        // Compare original and reversed strings
        if (result.equals(str)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
