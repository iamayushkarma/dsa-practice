package patterns.trees.binarytree.properties;

public class CountCompleteTreeNodes {

    /*
     * Problem : Count Complete Tree Nodes
     * LeetCode : #222
     * Link:
     * https://leetcode.com/problems/count-complete-tree-nodes/
     * Pattern : Binary Tree DFS (Complete Tree + Height Comparison)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used leftmost and rightmost height comparison to identify
     * perfect binary subtrees.
     *
     * - If the current node is null, return 0.
     * - Calculate the leftmost height of the current subtree.
     * - Calculate the rightmost height of the current subtree.
     *
     * - If both heights are equal, the subtree is a perfect
     * binary tree.
     * Number of nodes = 2^height - 1.
     *
     * - Otherwise, count the current node and recursively
     * count nodes in its left and right subtrees.
     *
     * Why It Works:
     * A complete binary tree has all levels completely filled
     * except possibly the last level, which is filled from left
     * to right.
     *
     * If the leftmost and rightmost heights are equal, the
     * subtree is perfect, meaning every level is completely filled.
     *
     * A perfect binary tree with height h contains:
     *
     * 2^h - 1 nodes
     *
     * If the heights differ, the subtree is not perfect,
     * so recursively count its left and right subtrees.
     *
     * Example:
     *
     * 1
     * / \
     * 2 3
     * / \ /
     * 4 5 6
     *
     * At root:
     * left height = 3
     * right height = 2
     *
     * Heights differ, so:
     * count = 1 + count(left) + count(right)
     *
     * Pattern Insight:
     * Use tree properties to avoid visiting every node.
     *
     * Key idea:
     * - Compare leftmost and rightmost heights.
     * - Equal heights indicate a perfect binary subtree.
     * - Calculate perfect subtree nodes directly using 2^h - 1.
     * - Otherwise, recursively count both subtrees.
     *
     * - This optimization avoids traversing every node
     * individually in a complete binary tree.
     *
     * Mistake I Made:
     * - None recorded.
     *
     * Time Complexity: O(log^2 n)
     * Each recursive level calculates subtree heights in O(log n),
     * and the recursion depth is O(log n).
     *
     * Space Complexity: O(log n)
     * Recursion stack for a complete binary tree.
     */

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

    public int countNodes(TreeNode root) {

        if (root == null)
            return 0;

        int leftHeight = calLeftHeight(root);
        int rightHeight = calRightHeight(root);

        // Equal heights mean the subtree is perfect.
        if (leftHeight == rightHeight) {
            return (int) (Math.pow(2, leftHeight) - 1);
        }

        // Otherwise, recursively count both subtrees.
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int calLeftHeight(TreeNode left) {

        int count = 0;

        while (left != null) {
            count++;
            left = left.left;
        }

        return count;
    }

    private int calRightHeight(TreeNode right) {

        int count = 0;

        while (right != null) {
            count++;
            right = right.right;
        }

        return count;
    }

    // ---------- Helper for main ----------

    public static void main(String[] args) {

        /*
         * 1
         * / \
         * 2 3
         * / \ /
         * 4 5 6
         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);

        CountCompleteTreeNodes solution = new CountCompleteTreeNodes();

        int result = solution.countNodes(root);

        // Expected: 6
        System.out.println("Total Nodes: " + result);
    }
}