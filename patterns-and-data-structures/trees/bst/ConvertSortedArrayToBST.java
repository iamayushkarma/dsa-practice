package patterns.trees.bst;

public class ConvertSortedArrayToBST {
    /*
     * Problem : Convert Sorted Array to Binary Search Tree
     * LeetCode : #108
     * Link:
     * https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
     * Pattern : Divide and Conquer (Build BST from Middle)
     * Difficulty : Easy
     * Date Solved: 28-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Recursively take the middle element of the current range
     * as the root.
     * - If st > end, the range is empty: return null.
     * - Build the left subtree from st to mid - 1.
     * - Build the right subtree from mid + 1 to end.
     *
     * Why It Works:
     * The array is sorted, so everything left of mid is smaller
     * and everything right of it is larger (BST rule).
     * Splitting at the middle keeps the two sides within one
     * element of each other, so the tree is height balanced.
     *
     * Example: nums = [-10,-3,0,5,9]
     *
     *          0         mid of whole array
     *        /   \
     *     -10     5      mid of each half
     *        \     \
     *        -3     9
     *
     * Result: [0,-10,5,null,-3,null,9]
     *
     * Pattern Insight:
     * "Sorted array" + "height balanced" is the trigger to
     * pick the middle and recurse on both halves.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n) // one node per element
     * Space Complexity: O(log n) // recursion depth, excluding
     * the output tree
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode sortedArrayToBST(int[] nums) {
        return buildTree(nums, 0, nums.length - 1);
    }

    public static TreeNode buildTree(int[] nums, int st, int end) {
        if (st > end)
            return null;

        int mid = st + (end - st) / 2;

        TreeNode head = new TreeNode(nums[mid]);

        head.left = buildTree(nums, st, mid - 1);
        head.right = buildTree(nums, mid + 1, end);

        return head;
    }

    // helper to print the tree in preorder
    private static void preorder(TreeNode root) {
        if (root == null)
            return;
        System.out.print(root.val + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        preorder(sortedArrayToBST(new int[] { -10, -3, 0, 5, 9 })); // Expected: 0 -10 -3 5 9
        System.out.println();

        preorder(sortedArrayToBST(new int[] { 1, 3 })); // Expected: 1 3
        System.out.println();
    }
}
