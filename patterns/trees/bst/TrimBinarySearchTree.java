package patterns.trees.bst;

public class TrimBinarySearchTree {
    /*
     * Problem : Trim a Binary Search Tree
     * LeetCode : #669
     * Link:
     * https://leetcode.com/problems/trim-a-binary-search-tree/
     * Pattern : BST DFS (Return Updated Subtree Root)
     * Difficulty : Medium
     * Date Solved: 29-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Recursed into both sides and assigned the results back,
     * but had no case that removed an out-of-range node.
     *
     * Optimal Approach:
     * Three cases at each node.
     * - root.val < low: return the trimmed right subtree.
     * - root.val > high: return the trimmed left subtree.
     * - In range: trim both sides and return root.
     *
     * Why It Works:
     * In a BST, if a node is too small, its whole left subtree
     * is too small, so only the right side can survive. The
     * same applies in reverse when a node is too big.
     *
     * Example: root = [3,0,4,null,2,null,null,1], low = 1,
     * high = 3
     *
     *       3             3
     *      / \           /
     *     0   4   ->    2
     *      \           /
     *       2         1
     *      /
     *     1
     *
     * Result: [3,2,null,1]
     *
     * Pattern Insight:
     * "Modify a tree" is a trigger for
     * root.child = recurse(root.child), and BST order tells
     * which side to throw away.
     *
     * Mistake I Made:
     * - Never removed any node
     * - Wrote an if without braces, so it controlled only the
     * next statement
     *
     * Time Complexity: O(n) // each node visited at most once
     * Space Complexity: O(h) // recursion depth
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null)
            return null;

        if (root.val < low)
            return trimBST(root.right, low, high);

        if (root.val > high)
            return trimBST(root.left, low, high);

        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);

        return root;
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
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(0);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(1);

        preorder(trimBST(root, 1, 3)); // Expected: 3 2 1
        System.out.println();

        System.out.println(trimBST(new TreeNode(1), 2, 3)); // Expected: null
    }
}
