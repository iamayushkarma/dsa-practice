package patterns.trees.binarytree.properties;

public class DiameterOfBinaryTree {
    /*
     * Problem : Diameter of Binary Tree
     * LeetCode : #543
     * Link:
     * https://leetcode.com/problems/diameter-of-binary-tree/
     * Pattern : Binary Tree DFS (Height + Global Max)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used DFS that returns the height of each subtree and
     * updates a global best along the way.
     * - height(null) = 0.
     * - At each node, get l = height(left), r = height(right).
     * - The longest path bending at this node is l + r (in edges),
     * so update best = max(best, l + r).
     * - Return 1 + max(l, r) to the parent as this node's height.
     * - The answer is best after visiting every node.
     *
     * Why It Works:
     * The longest path in a tree has a highest node where it
     * bends, using the left and right subtrees. Trying every
     * node as that bend point covers every possible path, so
     * the maximum of l + r over all nodes is the diameter.
     * The path doesn't have to pass through the root.
     *
     * Example: root = [1, 2, 3, 4, 5]
     *
     * 1 l=2, r=1 -> l+r=3 (best)
     * / \
     * 2 3 node 2: l=1, r=1 -> 2
     * / \
     * 4 5 leaves: l=0, r=0 -> 0
     *
     * Result: 3 (path 4 -> 2 -> 1 -> 3)
     *
     * Pattern Insight:
     * One DFS does two jobs.
     * Key idea:
     * - RETURN value: height going up (one side only):
     * 1 + max(l, r).
     * - SIDE EFFECT: best path through this node (both sides):
     * l + r.
     * - Diameter counts EDGES, so a single node gives 0.
     * - The same "return one thing, track another" pattern
     * solves Binary Tree Maximum Path Sum (#124) and
     * Longest Univalue Path (#687).
     *
     * Mistake I Made:
     * - Wrote if(root) as a condition, which doesn't compile
     * in Java (needs root == null).
     * - Returned 1 for a leaf, but the diameter counts edges,
     * not nodes.
     * - Added the answers of the two subtrees, which ignores
     * paths that skip the root.
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    // Find the length (in edges) of the longest path between any two nodes.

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

    private static int best;

    public static int diameterOfBinaryTree(TreeNode root) {
        best = 0;
        height(root);
        return best;
    }

    private static int height(TreeNode node) {
        // base case: empty node has height 0
        if (node == null)
            return 0;

        int l = height(node.left);
        int r = height(node.right);

        // longest path bending at this node
        best = Math.max(best, l + r);

        // height passed up to the parent
        return 1 + Math.max(l, r);
    }

    public static void main(String[] args) {
        // 1
        // / \
        // 2 3
        // / \
        // 4 5
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));

        System.out.println(diameterOfBinaryTree(root));
        // Expected: 3
    }
}