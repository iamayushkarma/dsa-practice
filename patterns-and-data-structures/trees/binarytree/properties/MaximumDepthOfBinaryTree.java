package patterns.trees.binarytree.properties;

public class MaximumDepthOfBinaryTree {
    /*-
     * Problem : Maximum Depth of Binary Tree
     * LeetCode : #104
     * Link:
     * https://leetcode.com/problems/maximum-depth-of-binary-tree/
     * Pattern : DFS (Bottom-Up Recursion)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Ask each child for its depth, then add the current
     * node.
     * - If root is null, return 0.
     * - Find the depth of the left and right subtrees.
     * - Return the larger one + 1.
     *
     * Why It Works:
     * A tree's depth is the root (1 level) plus the depth
     * of its taller subtree. The same is true for every
     * subtree, and an empty tree has depth 0.
     *
     * Dry run for [3,9,20,null,null,15,7]:
     *
     *        3
     *       / \
     *      9   20
     *         /  \
     *        15   7
     *
     * node    left    right    returns
     * 9       0       0        1
     * 15      0       0        1
     * 7       0       0        1
     * 20      1       1        2
     * 3       1       2        3
     *
     * Result: 3
     *
     * Pattern Insight:
     * This is bottom-up (postorder) DFS.
     * Key idea:
     * - Children answer first, then the parent combines
     *   their answers.
     * - No helper and no field are needed.
     * - The same shape helps with #110 and #543.
     * Compare with the top-down way: that passes depth down
     * and records a max, while this returns it upward.
     *
     * Mistake I Made:
     * - In my first top-down try, expected a local depth to
     *   change inside the helper. Java passes int by value.
     * - Passed depth++, which sends the old value. Use
     *   depth + 1.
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

    // Return the number of levels in the tree.

    public static int maxDepth(TreeNode root) {
        // base case: empty tree
        if (root == null)
            return 0;

        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(maxDepth(root));
        // Expected: 3
    }
}