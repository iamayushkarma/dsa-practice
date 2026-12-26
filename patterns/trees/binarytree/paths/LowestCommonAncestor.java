package patterns.trees.binarytree.paths;

public class LowestCommonAncestor {
    /*
     * Problem : Lowest Common Ancestor of a Binary Tree
     * LeetCode : #236
     * Link:
     * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
     * Pattern : Binary Tree DFS (Return Found Node Upward)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used one DFS where each call returns what it found in
     * its subtree.
     * - If root is null, or root is p or q, return root.
     * - Recurse into the left and right subtrees.
     * - If both sides returned a node, p and q are on different
     * sides, so this node is the LCA: return root.
     * - Otherwise return whichever side is non-null (or null
     * if both are null).
     *
     * Why It Works:
     * Each call returns one of three things: null (neither node
     * is below), p or q (found one), or the LCA (found both).
     * A node with a result from BOTH sides is the lowest point
     * that has p and q below it. If only one side has a result,
     * either both nodes are there (the answer is already in it)
     * or only one is, so it is passed up unchanged.
     * Returning early at p or q also covers the case where one
     * node is the ancestor of the other, since a node counts as
     * its own descendant.
     *
     * Example: root = [3,5,1,6,2,0,8,null,null,7,4], p = 6, q = 4
     *
     *            3          left=5, right=null -> returns 5
     *          /   \
     *         5     1       left=6, right=4 -> both found -> 5 is LCA
     *        / \   / \
     *       6   2 0   8     6 returns 6, 2 returns 4 (from its child)
     *          / \
     *         7   4
     *
     * Result: 5
     *
     * Pattern Insight:
     * DFS that returns a "found" signal upward.
     * Key idea:
     * - Return the node itself when p or q is hit: no need to
     * search below it.
     * - Both children non-null means the split point.
     * - Doesn't need parent pointers or paths: O(1) extra work
     * per node.
     * - For a BST (#235), use the ordering instead: go left if
     * both are smaller, right if both are larger.
     * - Compare nodes with ==, not by value, since the question
     * is about specific nodes.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    // Find the lowest node that has both p and q as descendants.

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // base case: empty, or found p or q
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // p and q are on different sides: this node is the split point
        if (left != null && right != null)
            return root;

        // pass up whichever side found something
        return left == null ? right : left;
    }

    public static void main(String[] args) {
        //          3
        //         / \
        //        5   1
        //       / \ / \
        //      6  2 0  8
        //        / \
        //       7   4
        TreeNode n3 = new TreeNode(3);
        TreeNode n5 = new TreeNode(5);
        TreeNode n1 = new TreeNode(1);
        TreeNode n6 = new TreeNode(6);
        TreeNode n2 = new TreeNode(2);
        TreeNode n0 = new TreeNode(0);
        TreeNode n8 = new TreeNode(8);
        TreeNode n7 = new TreeNode(7);
        TreeNode n4 = new TreeNode(4);

        n3.left = n5;
        n3.right = n1;
        n5.left = n6;
        n5.right = n2;
        n1.left = n0;
        n1.right = n8;
        n2.left = n7;
        n2.right = n4;

        System.out.println(lowestCommonAncestor(n3, n5, n1).val); // Expected: 3
        System.out.println(lowestCommonAncestor(n3, n5, n4).val); // Expected: 5
        System.out.println(lowestCommonAncestor(n3, n6, n4).val); // Expected: 5
    }
}
