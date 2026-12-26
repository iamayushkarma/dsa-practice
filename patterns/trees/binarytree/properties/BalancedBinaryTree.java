package patterns.trees.binarytree.properties;

public class BalancedBinaryTree {
    /*
     * Problem : Balanced Binary Tree
     * LeetCode : #110
     * Link:
     * https://leetcode.com/problems/balanced-binary-tree/
     * Pattern : Binary Tree DFS (Height + Early Exit Signal)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used one DFS that returns the height, or -1 if the
     * subtree is unbalanced.
     * - calHeight(null) = 0.
     * - Get the left height. If it is -1, return -1 at once.
     * - Get the right height. If it is -1, return -1 at once.
     * - If |left - right| > 1, this node is unbalanced: return -1.
     * - Otherwise return 1 + max(left, right).
     * - The tree is balanced if the root's result is not -1.
     *
     * Why It Works:
     * Balanced means EVERY node has subtree heights that differ
     * by at most 1. Returning -1 passes "something below is
     * unbalanced" all the way up, so the answer is decided in
     * a single pass and heights are never recomputed.
     *
     * Example: root = [1, 2, 2, 3, null, null, 3, 4, null, null, 4]
     *
     * 1
     * / \
     * 2 2 node 2 (left): left=2, right=0
     * / \ |2 - 0| > 1 -> returns -1
     * 3 3 -1 travels up to the root
     * / \
     * 4 4
     *
     * Result: false
     *
     * Pattern Insight:
     * One DFS returns a height and also signals failure.
     * Key idea:
     * - Use a sentinel value (-1) that can never be a real
     * height, to carry "unbalanced" upward.
     * - Checking only the root is wrong: every node must pass.
     * - Naive version calls height() at every node and costs
     * O(n^2). The sentinel version costs O(n).
     * - Same "return one thing, signal another" idea as
     * Diameter of Binary Tree (#543).
     *
     * Mistake I Made:
     * - Used < 1 instead of <= 1, so a difference of 1 was
     * wrongly treated as unbalanced.
     * - Checked the height difference only at the root, so a
     * deeper unbalanced node was missed.
     * - Recomputed height() at each level (O(n^2)) before
     * switching to the single-pass -1 version.
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    // Check whether every node has left and right heights differing by at most 1.

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static boolean isBalanced(TreeNode root) {
        return calHeight(root) != -1;
    }

    private static int calHeight(TreeNode root) {
        // base case: empty node has height 0
        if (root == null)
            return 0;

        // unbalanced below on the left: pass the signal up
        int left = calHeight(root.left);
        if (left == -1)
            return -1;

        // unbalanced below on the right: pass the signal up
        int right = calHeight(root.right);
        if (right == -1)
            return -1;

        // unbalanced at this node
        if (Math.abs(left - right) > 1)
            return -1;

        // normal height
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        // Balanced: 1
        // / \
        // 2 3
        // /
        // 4
        TreeNode balanced = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), null),
                new TreeNode(3));

        // Not balanced: node 2 (left) has heights 2 and 0
        TreeNode unbalanced = new TreeNode(1,
                new TreeNode(2, new TreeNode(3, new TreeNode(4), null), null),
                new TreeNode(2, null, new TreeNode(3, null, new TreeNode(4))));

        System.out.println(isBalanced(balanced)); // Expected: true
        System.out.println(isBalanced(unbalanced)); // Expected: false
    }
}