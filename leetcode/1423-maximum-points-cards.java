// Use prefix/suffix sums to try taking i cards from the front and k - i from
// the back, for every i = 0..k. Return the maximum score. O(n) time and space.
class Solution {
    // here ps is prefix sum and ss is sufix sum
    public int maxScore(int[] cardPoints, int k) {
        int[] ps = new int[cardPoints.length];
        ps[0] = cardPoints[0];
        for (int i=1; i<k; i++) {
            ps[i] = ps[i-1] + cardPoints[i];
        }

        int[] ss = new int[cardPoints.length];
        ss[cardPoints.length - 1] = cardPoints[cardPoints.length - 1];
        for (int i=1; i<k; i++) {
            int index = cardPoints.length - 1 - i;
            ss[index] = ss[index+1] + cardPoints[index];
        }

        //System.out.println(Arrays.toString(ps));
        //System.out.println(Arrays.toString(ss));

        // now just takes two points and find the maximum sum of two points
        // i represents number of elements picked from left side and remaining picked from right side
        int mx = 0;
        for (int i = 0; i<=k; i++) {
            int leftIndex = i-1;
            int rightIndex = cardPoints.length - 1 - (k-1) + i;

            int sum = 0;
            if (leftIndex >= 0 && leftIndex < cardPoints.length) {
                sum += ps[leftIndex];
            }
            if (rightIndex >= 0 && rightIndex < cardPoints.length) {
                sum += ss[rightIndex];
            }
            //System.out.println("("+leftIndex+", "+rightIndex+") having sum = " + sum );
            mx = Math.max(mx, sum);
        }
        
        return mx;
    }
}

// this is simpler and better implementation and also note variable names are much better
// very good approach. just simplied problem to number of cards we need to pick from front. like if total is 5, then from front we can pick 0,1,2,3,4,5 - so using dp we try all these combinations
// other method is to skip 2 arrays and directly compute them without extra space
// sliding window can also be used (interesting). set (n-k) window starting from 0th index and move it to right one by one - during this movement you just have to find smallest sum of this window
class Solution2 {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        int[] frontSetOfCards = new int[k + 1];
        int[] rearSetOfCards = new int[k + 1];

        for (int i = 0; i < k; i++) {
            frontSetOfCards[i + 1] = cardPoints[i] + frontSetOfCards[i];
            rearSetOfCards[i + 1] = cardPoints[n - i - 1] + rearSetOfCards[i];
        }

        int maxScore = 0;
        // Each i represents the number of cards we take from the front.
        for (int i = 0; i <= k; i++) {
            int currentScore = frontSetOfCards[i] + rearSetOfCards[k - i];
            maxScore = Math.max(maxScore, currentScore);
        }
        
        return maxScore;
    }
}
