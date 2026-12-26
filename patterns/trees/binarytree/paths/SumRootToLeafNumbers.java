package patterns.trees.binarytree.paths;

public class SumRootToLeafNumbers {
    /*
     * Problem : Sum Root to Leaf Numbers
     * LeetCode : #129
     * Link:
     * https://leetcode.com/problems/sum-root-to-leaf-numbers/
     * Pattern : Binary Tree DFS (Carry a Value Down, Add at Leaves)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used DFS that carries the number built so far down the path.
     * - At each node, count = count * 10 + root.val.
     * - If the node is a leaf (no left, no right), add count to
     * the running total sum.
     * - Recurse into the left and right children with the new
     * count.
     * - A null node returns at once.
     *
     * Why It Works:
     * Each root-to-leaf path is one number, and its digits are
     * added from the top down. Multiplying by 10 before adding
     * the next digit shifts the earlier digits left, so the path
     * 4 -> 9 -> 5 builds 4, then 49, then 495. Only leaves end a
     * path, so only leaves add to the total. count is passed by
     * value, so each branch has its own copy and no undo is needed.
     *
     * Example: root = [4, 9, 0, 5, 1]
     *
     * 4 count = 4
     * / \
     * 9 0 count = 49 and 40 (leaf, adds 40)
     * / \
     * 5 1 count = 495 (leaf) and 491 (leaf)
     *
     * Result: 495 + 491 + 40 = 1026
     *
     * Pattern Insight:
     * Path-value DFS, a cousin of Path Sum II (#113).
     * Key idea:
     * - Pass the running value as a parameter. Because ints are
     * copied, there is nothing to backtrack, unlike the list in
     * #113.
     * - Check for a LEAF before adding to the total, so a node
     * with one child doesn't end a path.
     * - Can also be written to return the sum instead of using a
     * field: return countSum(left, v) + countSum(right, v), and
     * return v at a leaf.
     * - If the sum is kept in a field, reset it at the start of
     * each call, or a second call on the same object adds to the
     * old total.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    // Sum all numbers formed by root-to-leaf paths, reading digits top to bottom.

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

    private static int sum;

    public static int sumNumbers(TreeNode root) {
        sum = 0;
        countSum(root, 0);
        return sum;
    }

    private static void countSum(TreeNode root, int count) {
        if (root == null)
            return;

        // shift the digits so far left and add this node's digit
        count = (count * 10) + root.val;

        // a leaf ends the path: add the finished number
        if (root.left == null && root.right == null) {
            sum += count;
        }

        countSum(root.left, count);
        countSum(root.right, count);
    }

    public static void main(String[] args) {
        // 4
        // / \
        // 9 0
        // / \
        // 5 1
        TreeNode root = new TreeNode(4,
                new TreeNode(9, new TreeNode(5), new TreeNode(1)),
                new TreeNode(0));

        System.out.println(sumNumbers(root));
        // Expected: 1026

        // 1
        // / \
        // 2 3
        TreeNode small = new TreeNode(1, new TreeNode(2), new TreeNode(3));

        System.out.println(sumNumbers(small));
        // Expected: 25 (12 + 13)
    }
}