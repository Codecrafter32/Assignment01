/** 
 * Problem 2: Array Transformation Cost Minimization
You are given an integer array A of size N. You can perform the following operation any
number of times:
• Choose any index i and replace A[i] with A[i] + K or A[i] - K, where K is a fixed
integer.
Your goal is to:
• Transform the array such that all elements become equal.
• Return the minimum total number of operations required, or -1 if it is not possible.
 Input Format:
• First line: Integer N
• Second line: N space-separated integers (array A)
• Third line: Integer K
 Output Format:
• Print minimum number of operations or -1
 Constraints:
• 1≤N≤105
• 1≤A[i],K≤109
 Example:
Input:
5
2 4 6 8 10
2
Output:
6
 Explanation:
Convert all elements to 6:
• 2 → 6 (2 steps)
• 4 → 6 (1 step)
• 6 → 6 (0 steps)
• 8 → 6 (1 step)
• 10 → 6 (2 steps)
Total operations = 6
**/
import java.util.*;

public class problem2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int[] A = new int[N];

        for (int i = 0; i < N; i++) {
            A[i] = scanner.nextInt();
        }
        int K = scanner.nextInt();
        System.out.println(minOpToEqualize(A, K));

        scanner.close();
    }
    private static long minOpToEqualize(int[] A, int K) {
        int n = A.length;
// Step 1: Feasibility check
        int remainder = A[0] % K;
        for (int num : A) {
            if (num % K != remainder) {
                return -1;
            }
        }
 // Step 2: Normalize values
        int[] B = new int[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }
// Step 3: Find median
        Arrays.sort(B);
        int median = B[n / 2];
   // Step 4: Calculate operations
        long operations = 0;
        for (int num : B) {
            operations += Math.abs(num - median);
        }

        return operations;
    }
}