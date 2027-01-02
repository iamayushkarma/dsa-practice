package patterns.trees.bst;

import java.util.*;

public class TwoSumIVInputIsBST {
    /*
     * Problem : Two Sum IV - Input is a BST
     * LeetCode : #653
     * Link:
     * https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
     * Pattern : Binary Tree DFS + Hashing
     * Difficulty : Easy
     * Date Solved: 28-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * DFS with a HashSet of values already seen.
     * - If root is null, return false.
     * - If k - root.val is in the set, a pair exists.
     * - Otherwise add root.val and search both subtrees.
     *
     * Why It Works:
     * For any valid pair, whichever node is visited second
     * finds the first one in the set. Checking before adding
     * stops a node from pairing with itself.
     *
     * Example: root = [5,3,6,2,4,null,7], k = 9
     *
     *         5        visit 5 -> need 4, set {5}
     *       /   \      visit 3 -> need 6, set {5,3}
     *      3     6     visit 2 -> need 7, set {5,3,2}
     *     / \     \    visit 4 -> need 5, found
     *    2   4     7
     *
     * Result: true
     *
     * Pattern Insight:
     * "Two values that add to k" is the Two Sum trigger.
     * The same set works on any binary tree. To use the BST
     * order, take the inorder list and use two pointers.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n) // average, each node visited once
     * Space Complexity: O(n) // set and recursion
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return buildMap(root, k, set);
    }

    private static boolean buildMap(TreeNode root, int k, HashSet<Integer> set) {
        if (root == null)
            return false;

        if (set.contains(k - root.val))
            return true;
        set.add(root.val);
        return buildMap(root.left, k, set) || buildMap(root.right, k, set);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);

        System.out.println(findTarget(root, 9)); // Expected: true
        System.out.println(findTarget(root, 28)); // Expected: false
        System.out.println(findTarget(new TreeNode(1), 2)); // Expected: false
    }
}
