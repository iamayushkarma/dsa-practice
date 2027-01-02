package patterns.trees.bst;

import java.util.*;

public class KthSmallestElementInBST {
    /*
     * Problem : Kth Smallest Element in a BST
     * LeetCode : #230
     * Link:
     * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
     * Pattern : BST Inorder Traversal (Iterative with Stack)
     * Difficulty : Medium
     * Date Solved: 28-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Did a recursive inorder traversal, stored every value in
     * a list and returned list.get(k - 1).
     * O(n) time and O(n) space.
     *
     * Optimal Approach:
     * Iterative inorder traversal with a stack.
     * - Push nodes while going as far left as possible.
     * - Pop one: it is the next smallest value.
     * - Decrease k. If it is 0, return this value.
     * - Otherwise move to the right child.
     *
     * Why It Works:
     * Inorder traversal of a BST visits values in increasing
     * order, so the kth node popped is the kth smallest.
     *
     * Example: root = [5,3,6,2,4,null,null,1], k = 3
     *
     *           5        stack: 5,3,2,1
     *          / \       pop 1 -> k = 2
     *         3   6      pop 2 -> k = 1
     *        / \         pop 3 -> k = 0
     *       2   4
     *      /
     *     1
     *
     * Result: 3
     *
     * Pattern Insight:
     * "kth smallest" in a BST is the trigger for inorder, and
     * a stack lets you stop early.
     *
     * Mistake I Made:
     * - Returned list.get(k) although the list is 0-indexed
     * - Used a loop to reach the index, which never ended
     * when k equalled the list size
     *
     * Time Complexity: O(h + k)
     * Space Complexity: O(h)
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = root;

        while (!stack.isEmpty() || node != null) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();

            if (--k == 0) {
                return node.val;
            }
            node = node.right;
        }

        return -1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);

        System.out.println(kthSmallest(root, 1)); // Expected: 1
        System.out.println(kthSmallest(root, 3)); // Expected: 3
        System.out.println(kthSmallest(root, 6)); // Expected: 6
    }
}
