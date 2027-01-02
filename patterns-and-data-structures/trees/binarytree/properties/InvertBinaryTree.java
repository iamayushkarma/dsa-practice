package patterns.trees.binarytree.properties;

public class InvertBinaryTree {
    /*-
     * Problem : Invert Binary Tree
     * LeetCode : #226
     * Link:
     * https://leetcode.com/problems/invert-binary-tree/
     * Pattern : DFS (Recursive Tree Traversal)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Swap the left and right children of every node.
     * - If root is null, return null.
     * - Swap the left and right subtrees.
     * - Recursively invert the left subtree.
     * - Recursively invert the right subtree.
     * - Return the current root.
     *
     * Why It Works:
     * Every node needs its left and right children swapped.
     * Recursively applying the same operation to both
     * subtrees ensures that the entire tree is inverted.
     *
     * Dry Run for [4,2,7,1,3,6,9]:
     *
     * Original Tree:          Inverted Tree:
     *
     *       4                       4
     *      / \                     / 
     *     2   7                   7   2
     *    / \ / \                 / \ / 
     *   1  3 6  9               9  6 3  1
     *
     * Step-by-step:
     * 1. At node 4: swap 2 and 7.
     * 2. At node 7: swap 6 and 9.
     * 3. At node 2: swap 1 and 3.
     * 4. Leaf nodes have no children to swap.
     *
     * Result: [4,7,2,9,6,3,1]
     *
     * Pattern Insight:
     * This is recursive DFS (preorder traversal).
     * Key idea:
     * - Process the current node first.
     * - Swap its left and right children.
     * - Recursively process both subtrees.
     * - No helper method or extra tree is required.
     *
     * Mistake I Made:
     * - No mistake in the original implementation.
     * - Important: Swap the children before making
     *   recursive calls so both subtrees are inverted.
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

    // Invert the binary tree using recursive DFS.

    public static TreeNode invertTree(TreeNode root) {
        // base case: empty tree
        if (root == null)
            return root;

        // swap left and right children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // recursively invert both subtrees
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(7, new TreeNode(6), new TreeNode(9)));

        TreeNode inverted = invertTree(root);

        System.out.println(inverted.val);
        // Expected root: 4
        // Expected tree: [4,7,2,9,6,3,1]
    }
}