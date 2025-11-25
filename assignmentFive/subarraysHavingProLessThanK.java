package assignmentFive;
import java.util.*;
public class subarraysHavingProLessThanK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---- INPUT PART ----
        int n = sc.nextInt();   // array ka size
        long k = sc.nextLong(); // product ko jis se chhota hona hai (k)

        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong(); // array ke elements input
        }

        // IMPORTANT EDGE CASE:
        // agar k <= 1 hai, to koi bhi positive numbers ka product < k nahi ho sakta
        // (kyunki min product = 1 hoga, wo bhi < 1 nahi ho sakta)
        if (k <= 1) {
            System.out.println(0);
            return;
        }

        long count = 0;     // final answer: kitne subarrays ka product < k
        long product = 1;   // current window ka product
        int left = 0;       // sliding window ka left pointer

        // ---- SLIDING WINDOW LOGIC ----
        for (int right = 0; right < n; right++) {
            // window ko right side se expand kar rahe hain
            product *= arr[right];

            // agar product bada ya equal ho gaya k se,
            // to left side se window chhoti karni padegi
            while (product >= k && left <= right) {
                product /= arr[left]; // left element ko product se hata rahe (divide)
                left++;               // left pointer aage badha rahe
            }

            // yahan tak aate hi product < k ho chuka hai

            // Ab jitne elements window me hain (left se right tak),
            // utne CONTIGUOUS subarrays hain jo right index pe end ho rahe hain
            // aur un sab ka product < k hoga
            // Example: window = [2,3,4]
            // right = index of 4, left = index of 2
            // valid subarrays ending at right: [4], [3,4], [2,3,4]
            // count increase = (right - left + 1)
            count += (right - left + 1);
        }

        // ---- OUTPUT ----
        System.out.println(count);
    }
}
