import java.util.*;

// solutions basic idea is very simple, for each index we have to find element in right side of that index which is just greater than that element. or just smaller than that element. iteration will give O(n2) time complexity. Instead, we will optimize it using next greater element.

// Finding understanding brute force leads to the solution.

// hint: when jumping higher, we want to go to just higher value point (equal or higher) -> this can be easily solved using tree map's ceiling key
// at each index, where we want to jump next is determined by first finding exact value (using util methods) and then finding its index using map.
// brute force solution will be O(n^2) - scanning right side for each index
// good explanation - https://www.youtube.com/watch?v=r2I7KIqHTPU&t=18s
class Solution {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        if (n == 1) {
            return 1;
        }

        boolean[] higher = new boolean[n];
        boolean[] lower = new boolean[n];
        higher[n-1] = lower[n-1] = true;

        // here key is value and value is index - (value, index)
        TreeMap<Integer, Integer> map = new TreeMap<>();
        map.put(arr[n-1], n-1);

        for (int i=n-2; i>=0; i--) {
            int val = arr[i];

            Integer hi = map.ceilingKey(val);
            Integer lo = map.floorKey(val);

            if (hi != null) {
                higher[i] = lower[map.get(hi)];
            }

            if (lo != null) {
                lower[i] = higher[map.get(lo)];
            }

            map.put(val, i);
        }

        int count = 0;
        for (boolean b : higher) {
            if (b) count++;
        }

        return count;
    }
}

// Solution 2 using monotonic stack

/**
 * Count the starting indices that can reach the last index. Jumps alternate:
 * odd, even, odd, ...
 *   - Odd jump from i:  go right to the smallest value >= arr[i].
 *   - Even jump from i: go right to the largest value  <= arr[i].
 *   - If values tie, jump to the leftmost of them.
 *
 * Step 1: find each index's jump destination (oddNext / evenNext).
 *   Each destination must satisfy two conditions: the right value AND a position to the right.
 *   - Sorting handles the value. Sort the indices by value (a "ranking").
 *     Everyone after me in the ranking has an acceptable value, best candidate first.
 *     Example: arr = [10, 13, 12, 14, 15] gives the ranking [0, 2, 1, 3, 4].
 *   - The stack handles the position. Walking through the ranking, my destination is
 *     the first index after me that is also to my right (a larger index).
 *     This is the "next greater element" problem, solved with a monotonic stack by
 *     scanning the ranking right to left: pop candidates smaller than me, and the
 *     stack's top (if any) is my destination.
 *     Example: 0 -> 2, 2 -> 3 (skips 1, which is on its left), 1 -> 3, 3 -> 4, 4 -> none.
 *   - Even jumps reuse the same logic with the ranking sorted largest to smallest.
 *
 * Step 2: walk backward from the end.
 *   - odd[i]:  the end is reachable from i when the next jump is odd.
 *   - even[i]: the end is reachable from i when the next jump is even.
 *   - odd[i] = even[oddNext[i]] and even[i] = odd[evenNext[i]].
 *   - The answer counts the true values in odd[], because the first jump is always odd.
 *
 * Time: O(n log n) for the sorting. Space: O(n).
 */
class Solution2 {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return 0;
        }

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Odd jumps prefer the smallest value >= arr[i], breaking ties by earliest index.
        Arrays.sort(indices, (i, j) -> {
            int byValue = Integer.compare(arr[i], arr[j]);
            return byValue != 0 ? byValue : Integer.compare(i, j);
        });
        int[] oddNext = makeNext(indices, n);

        // Even jumps prefer the largest value <= arr[i], also breaking ties by earliest index.
        Arrays.sort(indices, (i, j) -> {
            int byValue = Integer.compare(arr[j], arr[i]);
            return byValue != 0 ? byValue : Integer.compare(i, j);
        });
        int[] evenNext = makeNext(indices, n);

        boolean[] odd = new boolean[n];
        boolean[] even = new boolean[n];
        // odd[i]/even[i] mean the end is reachable when the next jump from i is odd/even.
        // The last index is already at the destination, regardless of the next jump type.
        odd[n - 1] = true;
        even[n - 1] = true;

        int count = 1;
        for (int i = n - 2; i >= 0; i--) {
            // An odd jump is successful if its destination can finish with an even jump.
            if (oddNext[i] != -1) {
                odd[i] = even[oddNext[i]];
            }
            // An even jump is successful if its destination can finish with an odd jump.
            if (evenNext[i] != -1) {
                even[i] = odd[evenNext[i]];
            }
            if (odd[i]) {
                count++;
            }
        }

        return count;
    }

    // This is the main logic of this solution.
    // For each index, finds the first index after it in `order` that is also larger
    // (i.e. to its right in arr). This is "next greater element" on the ranking.
    // Scan the ranking right to left with a stack of candidates (top = closest):
    //   - pop candidates smaller than the current index; they are on its left, and the
    //     current index is closer and larger, so they can never be anyone's answer again.
    //   - the remaining top, if any, is the destination; otherwise next stays -1.
    //   - push the current index as a candidate for indices further left in the ranking.
    private int[] makeNext(Integer[] order, int n) {
        int[] next = new int[n];
        Arrays.fill(next, -1);

        Deque<Integer> stack = new ArrayDeque<>();
        for (int k = order.length - 1; k >= 0; k--) {
            int index = order[k];
            while (!stack.isEmpty() && stack.peek() < index) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                next[index] = stack.peek();
            }
            stack.push(index);
        }

        return next;
    }
}
