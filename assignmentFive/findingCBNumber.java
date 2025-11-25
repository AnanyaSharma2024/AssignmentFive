package assignmentFive;

import java.util.Scanner;

public class findingCBNumber {

    // ---------------- CHECK IF NUMBER IS CB NUMBER ----------------
    static boolean isCB(long num) {
        // 0 and 1 are not CB numbers
        if (num == 0 || num == 1) return false;

        // List of CB prime numbers
        int[] cb = {2,3,5,7,11,13,17,19,23,29};

        // If num matches any CB prime number → it is CB
        for (int x : cb) {
            if (num == x) return true;
        }

        // Otherwise, it must NOT be divisible by any CB prime
        for (int x : cb) {
            if (num % x == 0) return false;
        }

        return true; // valid CB number
    }

    // --------------- CHECK IF SUBSTRING INDEXES ARE FREE ---------------
    static boolean isFree(boolean[] used, int l, int r) {
        for (int i = l; i <= r; i++) {
            if (used[i]) return false; // index already taken
        }
        return true;
    }

    // ---------------------------- MAIN --------------------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();      // length of string
        String s = sc.nextLine();  // input string (nextLine to avoid skipping)

        if (s.length() == 0) {
            s = sc.nextLine(); // ensures we actually read the number string
        }

        boolean[] used = new boolean[n]; // tracks used indexes
        int count = 0;

        // Try all substring lengths (1 → n)
        for (int len = 1; len <= n; len++) {

            // For each starting index
            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1; // ending index

                String sub = s.substring(i, j + 1);
                long num = Long.parseLong(sub);

                // Check if substring is CB AND not overlapping
                if (isCB(num) && isFree(used, i, j)) {

                    // Mark all indexes used
                    for (int k = i; k <= j; k++) {
                        used[k] = true;
                    }

                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
