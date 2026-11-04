import java.util.*;
// current solution counts each element’s contribution using left and right boundaries
class Solution {
    public int sumSubarrayMins(int[] arr) {
        int[] pss = previousSmallerOrEqual(arr);
        int[] ns = nextSmaller(arr);

        //System.out.println("pss: " + Arrays.toString(pss));
        //System.out.println("ns: " + Arrays.toString(ns));

        int mod = (int)(1e9 + 7); // here 1e9 = 10^9
        // int mod = 1000000007; // same
        long total = 0;
        for (int i=0; i<arr.length; i++) {
            int left = i - pss[i];
            int right = ns[i] - i;
            long freq = (left * right)% mod;
            total += (arr[i] * 1L * freq) % mod;
        }

        return (int)(total % mod);
    }

    private int[] nextSmaller(int[] arr) {
        Stack<Integer> st = new Stack<>(); // store indices
        int[] ns = new int[arr.length];
        for (int i=arr.length - 1; i>=0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            ns[i] = st.isEmpty() ? arr.length : st.peek();
            st.push(i);
        }
        return ns;
    }

    private int[] previousSmallerOrEqual(int[] arr) {
        Stack<Integer> st = new Stack<>(); // store indices
        int[] ps = new int[arr.length];
        for (int i=0; i<arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            ps[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return ps;
    }
}

// Good thought process but it is giving time limit exceeded
class Solution2{
    public int sumSubarrayMins(int[] arr) {
        long sum = 0;
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> l = new LinkedList<>();

        // all elements added at level 1
        for (int n : arr) {
            q.add(n);
            l.add(1);
            sum += n;
        }

        while (!q.isEmpty()) {
            int num = q.remove();
            int level = l.remove();

            if (!q.isEmpty() && level == l.peek()) {
                int mn = Math.min(num, q.peek());
                sum += mn;
                q.add(mn);
                l.add(level + 1);
            }
        }

        return (int)(sum % 1000000007L);
    }
}

/*
 * Main idea: group subarrays by their ending index and reuse earlier minimum sums.
 * The previous smaller-or-equal element separates starts whose minimum stays unchanged
 * from newer starts whose minimum is arr[i]. The stack finds this boundary efficiently.
 *
 * Monotonic stack + DP Solutions: dp[i] sums minimums of all subarrays ending at i.
 * Pop larger values to find j, the previous smaller-or-equal index.
 * Starts <= j keep their minimum when extended to i, contributing dp[j].
 * Starts from j + 1 to i have minimum arr[i], contributing (i - j) * arr[i].
 * Thus dp[i] = dp[j] + (i - j) * arr[i]; if j = -1, dp[i] = (i + 1) * arr[i].
 * Sum dp[i] modulo 1e9 + 7. Time O(N), space O(N); each index is pushed/popped at most once.
 */
class Solution3 {
    int sumSubarrayMins(int[] arr) {
        final int mod = 1_000_000_007;
        long[] dp = new long[arr.length];
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }

            int j = stack.isEmpty() ? -1 : stack.peek();
            long previous = j == -1 ? 0 : dp[j];

            dp[i] = (previous + (i - j) * (long) arr[i]) % mod;
            total = (total + dp[i]) % mod;

            stack.push(i);
        }

        return (int) total;
    }
}

// cleaner solution
class Solution4 {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1000000007;

        Stack<Integer> stack = new Stack<>();

        // make a dp array of the same size as the input array `arr`
        int[] dp = new int[arr.length];

        // making a monotonic increasing stack
        for (int i = 0; i < arr.length; i++) {
            // pop the stack until it is empty or
            // the top of the stack is greater than or equal to
            // the current element
            while (!stack.empty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }

            // either the previousSmaller element exists
            if (stack.size() > 0) {
                int previousSmaller = stack.peek();
                dp[i] = dp[previousSmaller] + (i - previousSmaller) * arr[i];
            } else {
                // or it doesn't exist, in this case the current element
                // contributes with all subarrays ending at i
                dp[i] = (i + 1) * arr[i];
            }
            // push the current index
            stack.push(i);
        }

        // Add all elements of the dp to get the answer
        long sumOfMinimums = 0;
        for (int count : dp) {
            sumOfMinimums += count;
            sumOfMinimums %= MOD;
        }

        return (int) sumOfMinimums;
    }
}
