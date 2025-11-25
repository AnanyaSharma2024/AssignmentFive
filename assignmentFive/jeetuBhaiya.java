package assignmentFive;

import java.util.Scanner;

public class jeetuBhaiya {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        while (T-- > 0) {
            
            String s = sc.next();
            int k = sc.nextInt();
            
            int[] freq = new int[256];
            int unique = 0;
            int start = 0;
            int maxLen = -1;   // store final answer
            
            // sliding window
            for (int end = 0; end < s.length(); end++) {
                char ch = s.charAt(end);
                
                // add character
                if (freq[ch] == 0) unique++;
                freq[ch]++;
                
                // shrink window until unique <= k
                while (unique > k) {
                    char left = s.charAt(start);
                    freq[left]--;
                    if (freq[left] == 0) unique--;
                    start++;
                }
                
                // check when unique == k
                if (unique == k) {
                    int len = end - start + 1;
                    if (len > maxLen) maxLen = len;
                }
            }
            
            System.out.println(maxLen);
        }
    }
}
