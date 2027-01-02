package patterns.trees.binarytree.paths;

public class PathSum {
    /*-
     * Problem : Path Sum
     * LeetCode : #112
     * Link:
     * https://leetcode.com/problems/path-sum/
     * Pattern : DFS (Top-Down Recursion)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Use DFS to find whether any root-to-leaf path
     * has a sum equal to targetSum.
     * - If root is null, return false.
     * - If the current node is a leaf, compare its value
     *   with the remaining targetSum.
     * - Subtract the current node's value from targetSum.
     * - Recursively check the left and right subtrees.
     * - Return true if either subtree finds a valid path.
     *
     * Why It Works:
     * Instead of maintaining a global sum, pass the
     * remaining targetSum through recursive calls.
     * Each node reduces the remaining target by its value.
     * At a leaf, if its value equals the remaining target,
     * a valid root-to-leaf path exists.
     *
     * Dry Run for [5,4,8,11,null,13,4,7,2,null,null,null,1]:
     *
     *             5
     *           /   
     *          4     8
     *         /     / 
     *        11    13  4
     *       /  \         
     *      7    2         1
     *
     * Target Sum: 22
     *
     * Node    Remaining Target
     * 5       22 - 5  = 17
     * 4       17 - 4  = 13
     * 11      13 - 11 = 2
     * 7       2 - 7   = -5
     * 2       2 - 2   = 0
     *
     * At leaf 2:
     * Remaining target = 2
     * Node value = 2
     * Match found!
     *
     * Result: true
     *
     * Pattern Insight:
     * This is DFS (Top-Down Recursion).
     * Key idea:
     * - Pass information from parent to children.
     * - Reduce the remaining target at every node.
     * - Check the condition only at leaf nodes.
     * - Use || because finding a valid path in either
     *   subtree is sufficient.
     * - No global variable or manual backtracking needed.
     *
     * Mistake I Made:
     * - Initially used a global sum variable.
     * - The sum from the left subtree affected the right
     *   subtree because both shared the same variable.
     * - Ignored recursive return values.
     * - Accessed root.left and root.right without checking
     *   whether root was null.
     * - Better approach: Pass the remaining target as
     *   a parameter and return recursive results.
     *
     * Time Complexity: O(n) // every node may be visited once
     * Space Complexity: O(h) // recursion stack, O(n) worst case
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

    // Check whether a root-to-leaf path has the target sum.

    public static boolean hasPathSum(TreeNode root, int targetSum) {

        // base case: empty tree
        if (root == null)
            return false;

        // check whether current node is a leaf
        if (root.left == null && root.right == null)
            return root.val == targetSum;

        // subtract current node value
        targetSum -= root.val;

        // check both subtrees
        return hasPathSum(root.left, targetSum)
                || hasPathSum(root.right, targetSum);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5,
                new TreeNode(4,
                        new TreeNode(11,
                                new TreeNode(7),
                                new TreeNode(2)),
                        null),
                new TreeNode(8,
                        new TreeNode(13),
                        new TreeNode(4,
                                null,
                                new TreeNode(1))));

        System.out.println(hasPathSum(root, 22));
        // Expected: true
    }
}