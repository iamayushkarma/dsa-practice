package patterns.trees.binarytree.traversal;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePostorderTraversal {
    /*-
     * Problem : Binary Tree Postorder Traversal
     * LeetCode : #145
     * Link:
     * https://leetcode.com/problems/binary-tree-postorder-traversal/
     * Pattern : DFS (Recursion, Left -> Right -> Root)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Visit the left subtree, then the right subtree, then
     * the root.
     * - Create one result list.
     * - Pass it to a recursive helper.
     * - If node is null, return.
     * - Recurse left and right, then add node.val.
     *
     * Why It Works:
     * Every subtree is itself a tree, so the same rule
     * applies at each node. A node's value is added only
     * after both of its subtrees are finished, which gives
     * postorder.
     *
     * Dry run for [3,9,20,null,null,15,7]:
     *
     *        3
     *       / \
     *      9   20
     *         /  \
     *        15   7
     *
     * finished node   list
     * 9               [9]
     * 15              [9,15]
     * 7               [9,15,7]
     * 20              [9,15,7,20]
     * 3               [9,15,7,20,3]
     *
     * Result: [9,15,7,20,3]
     *
     * Pattern Insight:
     * Postorder handles children before the parent.
     * Key idea:
     * - null is the base case.
     * - Use it when a node needs answers from its children,
     *   as in height (#104) and diameter (#543).
     * Compare with Preorder (#144): same code, only the
     * position of list.add changes.
     *
     * Mistake I Made:
     * -
     *
     * Time Complexity: O(n) // every node is visited once
     * Space Complexity: O(h) // recursion stack, h = tree height, O(n) worst case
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

    // Return node values in postorder.

    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        postorder(root, list);

        return list;
    }

    private static void postorder(TreeNode node, List<Integer> list) {
        // base case
        if (node == null)
            return;

        postorder(node.left, list); // left
        postorder(node.right, list); // right
        list.add(node.val); // root
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(postorderTraversal(root));
        // Expected: [9, 15, 7, 20, 3]
    }
}