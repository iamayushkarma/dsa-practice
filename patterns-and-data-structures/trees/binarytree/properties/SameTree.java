package patterns.trees.binarytree.properties;

public class SameTree {
    /*-
     * Problem : Same Tree
     * LeetCode : #100
     * Link:
     * https://leetcode.com/problems/same-tree/
     * Pattern : DFS (Recursion on Two Trees Together)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Walk both trees at the same time.
     * - If both nodes are null, they match.
     * - If only one is null, they differ.
     * - If the values differ, they differ.
     * - Otherwise compare left with left and right with
     *   right.
     *
     * Why It Works:
     * Two trees are the same only if their roots match and
     * both pairs of subtrees are the same. The null checks
     * compare the shape, and the value check compares the
     * data.
     *
     * Dry run for p = [1,2,3], q = [1,2,3]:
     *
     *      p:  1          q:  1
     *         / \            / \
     *        2   3          2   3
     *
     * call        result
     * (1,1)       values match, go down
     * ├── (2,2)   true (both children null)
     * └── (3,3)   true (both children null)
     *
     * Result: true
     *
     * Pattern Insight:
     * This is recursion on two trees in parallel.
     * Key idea:
     * - Check the null cases before reading val.
     * - && stops at the first mismatch.
     * - The same style solves Symmetric Tree (#101) and
     *   helps in Subtree of Another Tree (#572).
     *
     * Mistake I Made:
     * - Compared preorder lists without nulls. That loses
     *   the shape, so [1,2] and [1,null,2] looked the same.
     *
     * Time Complexity: O(n) // n = nodes in the smaller tree
     * Space Complexity: O(h) // recursion stack, h = tree height
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Check whether two trees have the same shape and values.

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        // both empty
        if (p == null && q == null)
            return true;

        // only one empty
        if (p == null || q == null)
            return false;

        if (p.val != q.val)
            return false;

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {
        TreeNode p = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode q = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println(isSameTree(p, q));
        // Expected: true

        TreeNode left = new TreeNode(1, new TreeNode(2), null);
        TreeNode right = new TreeNode(1, null, new TreeNode(2));
        System.out.println(isSameTree(left, right));
        // Expected: false
    }
}