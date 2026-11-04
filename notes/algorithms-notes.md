
# Cycle detection in Directed Graphs

In directed graphs, seeing an already visited node is ambiguous.

It could be:
1. A back edge to an ancestor in the current DFS path, which means cycle.
2. An edge to a node that was fully processed earlier from another path, which is not a cycle.

So You should use visted + InStack boolean arrays for this.

And encountering node which is already present in Instack means cycle is detected.

Equivalent alternative to visited + inStack:
use one 3-state color array.

0 = unvisited
1 = visiting (in current stack)
2 = done
Encountering color 1 means cycle.

So your current approach is correct and standard for directed graphs.

# Time complexity of DFS/BFS
O(E+N)

>> Important Learning
If edge list is given and you have to find shortest distance from src to all nodes, then prefer Bellman Ford Algorithm. It is much simpler to implement and understand.



# Moore's voting algorithm

Imagine a battlefield where different numbers represent different armies. 
When two different numbers meet, they fight and eliminate each other (1-to-1 cancellation).
Since the true majority element makes up more than half of the entire population, it can fight all other elements combined and still have at least one survivor standing at the end.

Example: LeetCode 169 and LeetCode 229 - Print element that appears more than n/2 times


We can use dynamic prefix sum, instead of dedicated prefix sum array:
- Realisation: In lots of array question, you dont need to save prefix sum entire array. you can just loop and calculate total sum till now and apply the algo.


# Shell Sort
- Sort array by taking multiple iterations. first floor(n/2) distance elements are compared and swaped and then n/4, ...
- This algo is better than insertion sort


>> Revise merge sort and quick sort - these are some of the most important algorithms


# Remember this Reverse LL Code

// just 2 variables are sufficient
private ListNode reverseList(ListNode head) {
    ListNode prev = null;
    ListNode current = head;

    while (current != null) {
        ListNode next = current.next;
        current.next = prev;
        prev = current;
        current = next;
    }

    return prev;
}


# String Advanced Algorithms (Not Important)
- KMP algorithm for substring matching
- Z Algorithm (create z array)
- Rabin Karp Algorithm (compare hash value)


>> Hint: Proper prefix which is also a suffix => LPS array in KMP algorithm

# Kahn's Algorithm: Original vs. Reversed Graph

- Standard Kahn's does NOT reverse the graph: repeatedly remove indegree-0 nodes and decrement their outgoing neighbors' indegrees.
- If fewer than N nodes are processed, a cycle exists.
- Remaining nodes are on a cycle OR reachable FROM a cycle, not necessarily on a cycle themselves. (V.Important)

1. Standard Graph (No Reversal)

• What it finds: Nodes inside the cycle PLUS any dead-end nodes downstream that are reachable by the cycle.
• Why: In a standard graph, if a cycle exists, the nodes inside the cycle never reach an in-degree of 0. Because they are never processed, they never decrement the in-degree of the nodes after them. Thus, everything downstream gets "stuck" and is flagged as part of the cycle group.

2. Reversed Graph

• When you need it: When you want to find only the exact nodes forming the loops, discarding any downstream dead-ends.

Remember: Normal Kahn's peels from SOURCES; reversed Kahn's peels from TERMINALS.
Time: O(N + E). Extra space with reverse adjacency: O(N + E).


