package assignmentFive;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class formBigestNumber {
    // Custom comparator: decides which string should come first
    static class CustomComparator implements Comparator<String> {
        public int compare(String a, String b) {
            String ab = a + b;
            String ba = b + a;

            // Sort in descending order
            return ba.compareTo(ab);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String[] arr = new String[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.next();
            }

            // Sort using custom comparator
            Arrays.sort(arr, new CustomComparator());

            // Edge case: if all numbers are "0"
            if(arr[0].equals("0")) {
                System.out.println("0");
                continue;
            }

            // Join all numbers
            StringBuilder result = new StringBuilder();
            for(String s : arr) {
                result.append(s);
            }

            System.out.println(result.toString());
        }
    }
}
