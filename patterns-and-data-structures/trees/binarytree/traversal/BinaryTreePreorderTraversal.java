package patterns.trees.binarytree.traversal;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePreorderTraversal {
    /*-
     * Problem : Binary Tree Preorder Traversal
     * LeetCode : #144
     * Link:
     * https://leetcode.com/problems/binary-tree-preorder-traversal/
     * Pattern : DFS (Recursion, Root -> Left -> Right)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Visit the root first, then the left subtree, then the
     * right subtree.
     * - Create one result list.
     * - Pass it to a recursive helper.
     * - If node is null, return.
     * - Add node.val, then recurse left and right.
     *
     * Why It Works:
     * Every subtree is itself a tree, so the same rule
     * applies at each node. The value is added before the
     * children are visited, which gives preorder. All calls
     * share one list, so nothing is lost.
     *
     * Dry run for [3,9,20,null,null,15,7]:
     *
     *        3
     *       / \
     *      9   20
     *         /  \
     *        15   7
     *
     * call            list
     * preorder(3)     [3]
     * ├── preorder(9)     [3,9]
     * └── preorder(20)    [3,9,20]
     *     ├── preorder(15)  [3,9,20,15]
     *     └── preorder(7)   [3,9,20,15,7]
     *
     * Result: [3,9,20,15,7]
     *
     * Pattern Insight:
     * This is the base template for DFS on a tree.
     * Key idea:
     * - null is the base case.
     * - Preorder adds before both calls, inorder (#94)
     *   between them, postorder (#145) after them.
     * - No backtracking, because nothing is undone.
     * Compare with Level Order (#102): that uses a queue,
     * while this uses the call stack.
     *
     * Mistake I Made:
     * - Called preorderTraversal() recursively, which made a
     *   new list each time and ignored it. Use a helper that
     *   shares one list.
     * - Forgot the final return statement.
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

    // Return node values in preorder.

    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        preorder(root, list);

        return list;
    }

    private static void preorder(TreeNode node, List<Integer> list) {
        // base case
        if (node == null)
            return;

        list.add(node.val); // root
        preorder(node.left, list); // left
        preorder(node.right, list); // right
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(preorderTraversal(root));
        // Expected: [3, 9, 20, 15, 7]
    }
}