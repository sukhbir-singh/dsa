import java.util.*;
// very nice pattern for priority queue: reprocess elements using a temporary list.
// TreeMap could be better choice because it stores map in sorted order by keys
// time complexity: O(nlogn)
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int len = hand.length;
        if (len % groupSize > 0) {
            return false;
        }

        // freq map
        Map<Integer, Integer> mp = new HashMap<>();
        Queue<Integer> pq = new PriorityQueue<>();
        for (int h: hand) {
            int cur = mp.getOrDefault(h, 0);
            if (cur == 0) {
                mp.put(h, 1);
                pq.add(h);
            } else {
                mp.put(h, cur + 1);
            }
        }

        // processing for each hand in each iteration
        while (!pq.isEmpty()) {
            int t = groupSize;
            List<Integer> temp = new ArrayList<>();
            int prev = pq.peek() - 1;

            // System.out.print("making batch: ");
            while (t > 0 && !pq.isEmpty()) {
                int num = pq.remove();
                // System.out.print(num + " ");
                if (prev + 1 != num) {
                    return false;
                }
                int newF = mp.get(num) - 1;
                mp.put(num, newF);

                if (newF > 0) {
                    temp.add(num);
                }
                prev = num;
                t--;
            }
            // System.out.println();

            // case when we are not able to make exactly size of group
            if (t > 0) {
                return false;
            }

            // add temp back to pq
            for (int temp1: temp) {
                pq.add(temp1);
            }
        }

        return true;
    }
}

// interesting solution - O(n)
class Solution2 {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        // HashMap to store the count of each card value
        HashMap<Integer, Integer> cardCount = new HashMap<>();
        for (int card : hand) {
            int count = cardCount.getOrDefault(card, 0);
            cardCount.put(card, count + 1);
        }

        for (int card : hand) {
            int startCard = card;
            // Find the start of the potential straight sequence
            while (cardCount.getOrDefault(startCard - 1, 0) > 0) {
                startCard--;
            }

            // Process the sequence starting from startCard
            while (startCard <= card) {
                while (cardCount.getOrDefault(startCard, 0) > 0) {
                    // Check if we can form a consecutive sequence of groupSize cards
                    for (int nextCard = startCard; nextCard < startCard + groupSize; nextCard++) {
                        if (cardCount.getOrDefault(nextCard, 0) == 0) {
                            return false;
                        }
                        cardCount.put(nextCard, cardCount.get(nextCard) - 1);
                    }
                }
                startCard++;
            }
        }

        return true;
    }
}
