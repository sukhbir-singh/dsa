// why mn+1 ? this adds all substrings where starting position is till mn
// Example: For "abca", at i = 3: 
// lastA = 3, lastB = 1, lastC = 2, so mn = 1
// Valid substrings ending here:
// Start 0: "abca"
// Start 1: "bca"
// Starting after 1 would exclude 'b'.
// There are mn + 1 = 2 possible starting positions, so we add 2 to ct.
class Solution {
    public int numberOfSubstrings(String s) {
        int lastA = -1, lastB = -1, lastC = -1;
        int ct = 0;
        for (int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a') {
                lastA = i;
            } else if (ch == 'b') {
                lastB = i;
            } else {
                lastC = i;
            }

            if (lastA != -1 && lastB != -1 && lastC != -1) {
                int mn = Math.min(lastA, lastB);
                mn = Math.min(mn, lastC);
                ct += mn + 1; // interesting
            }
        }
        return ct;
    }
}

// good solution
// sliding window
class Solution2 {
    public int numberOfSubstrings(String s) {
        int len = s.length();
        int left = 0, right = 0;
        // Track frequency of a, b, c
        int[] freq = new int[3];
        int total = 0;

        while (right < len) {
            // Add character at right pointer to frequency array
            char curr = s.charAt(right);
            freq[curr - 'a']++;

            // While we have all required characters
            while (hasAllChars(freq)) {
                // All substrings from current window to end are valid
                // Add count of these substrings to result
                total += len - right;

                // Remove leftmost character and move left pointer
                char leftChar = s.charAt(left);
                freq[leftChar - 'a']--;
                left++;
            }

            right++;
        }

        return total;
    }

    private boolean hasAllChars(int[] freq) {
        // Check if we have at least one of each character
        return freq[0] > 0 && freq[1] > 0 && freq[2] > 0;
    }
}