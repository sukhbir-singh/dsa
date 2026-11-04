/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
// Little tough implementation, but interesting at the same time
// Idea: using global index, we keep trying to add node as left or right child
// This is a good implementation using a single preorder input. 
// Otherwise not so optimized algorithm for BST is using preorder + inorder
class Solution {
    private int index;
    
    public TreeNode bstFromPreorder(int[] preorder) {
        index = 0;
        return recursion(preorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode recursion(int[] preorder, int lower, int upper) {
        if (index == preorder.length) {
            return null;
        }
        int val = preorder[index];
        if (val < lower || val > upper) {
            return null;
        }

        // valid range so create node
        TreeNode node = new TreeNode(val);
        index++;
        node.left = recursion(preorder, lower, val);
        node.right = recursion(preorder, val, upper);

        return node;
    }
}

// Binary-search each subtree boundary: O(n log n) worst-case time, O(h) space.
// Interesting - why we would be able to apply binary search on this is because remaining values are either less than current root or larger than current root. Its like W W W W R R R R R R R pattern and we have to find first R
// [8, 5, 1, 7, 10, 12]
//           ↑   ↑
//         right left
class Solution2 {
    public TreeNode bstFromPreorder(int[] preorder) {
        return recursion(preorder, 0, preorder.length - 1);
    }

    private TreeNode recursion(int[] preorder, int start, int end) {
        if (start > end) {
            return null;
        }

        TreeNode node = new TreeNode(preorder[start]);
        int left = start + 1;
        int right = end;

        // When it finishes, left = right + 1
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (preorder[mid] > node.val) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        node.left = recursion(preorder, start + 1, left - 1);
        node.right = recursion(preorder, left, end);
        return node;
    }
}