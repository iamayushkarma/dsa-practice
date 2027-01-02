package patterns.trees.bst;

public class ValidateBinarySearchTree {
    /*
     * Problem : Validate Binary Search Tree
     * LeetCode : #98
     * Link:
     * https://leetcode.com/problems/validate-binary-search-tree/
     * Pattern : BST DFS (Pass Valid Range Down)
     * Difficulty : Medium
     * Date Solved: 27-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Compared each node only with its direct children, then
     * recursed into both sides.
     * It failed: a deeper node can break an ancestor's limit,
     * and equal values were accepted.
     *
     * Optimal Approach:
     * DFS where every node must lie strictly inside (min, max).
     * - Start with Long.MIN_VALUE and Long.MAX_VALUE.
     * - Going left, the current value becomes the new max.
     * - Going right, the current value becomes the new min.
     * - A null node is valid.
     *
     * Why It Works:
     * The range carries the limits set by ALL ancestors, not
     * only the parent.
     *
     * Example: root = [5,4,6,null,null,3,7]
     *
     * 5
     * / \
     * 4 6 6 is in (5, max)
     * / \
     * 3 7 3 must be in (5, 6) -> fails
     *
     * Result: false
     *
     * Pattern Insight:
     * A BST rule applies to whole subtrees, so send
     * constraints from parent to child.
     * Another way: inorder traversal must be strictly
     * increasing.
     *
     * Mistake I Made:
     * - Checked only the immediate children
     * - Allowed duplicate values
     *
     * Edge Cases:
     * - Node equal to Integer.MIN_VALUE or MAX_VALUE: use
     * long bounds.
     *
     * Time Complexity: O(n) // each node visited at most once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // every value in this subtree must be strictly between min and max
    private static boolean isValid(TreeNode node, long min, long max) {
        if (node == null)
            return true;

        if (node.val <= min || node.val >= max)
            return false;

        return isValid(node.left, min, node.val)
                && isValid(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode a = new TreeNode(2);
        a.left = new TreeNode(1);
        a.right = new TreeNode(3);

        TreeNode b = new TreeNode(5);
        b.left = new TreeNode(4);
        b.right = new TreeNode(6);
        b.right.left = new TreeNode(3);
        b.right.right = new TreeNode(7);

        TreeNode c = new TreeNode(2);
        c.left = new TreeNode(2);
        c.right = new TreeNode(2);

        System.out.println(isValidBST(a)); // Expected: true
        System.out.println(isValidBST(b)); // Expected: false
        System.out.println(isValidBST(c)); // Expected: false
        System.out.println(isValidBST(new TreeNode(Integer.MAX_VALUE))); // Expected: true
    }
}