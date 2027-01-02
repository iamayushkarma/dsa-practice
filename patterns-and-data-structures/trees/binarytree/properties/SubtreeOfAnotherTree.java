package patterns.trees.binarytree.properties;

public class SubtreeOfAnotherTree {

    /*
     * Problem : Subtree of Another Tree
     * LeetCode : #572
     * Link:
     * https://leetcode.com/problems/subtree-of-another-tree/
     * Pattern : Binary Tree DFS (Recursive Subtree Search + Tree Comparison)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used two recursive functions:
     * 1. isSubtree() -> searches for a possible matching root.
     * 2. isSame() -> checks whether two trees are identical.
     *
     * - If the current root is null, return false because
     * no matching subtree can be found.
     * - At every node, call isSame() to check whether the
     * subtree rooted at the current node matches subRoot.
     * - If they match, return true.
     * - Otherwise, recursively search the left and right subtrees.
     *
     * isSame():
     * - If both nodes are null, return true.
     * - If only one node is null, return false.
     * - Compare the current node values.
     * - Recursively compare their left and right children.
     *
     * Why It Works:
     * A subtree must have the same root value and exactly
     * the same left and right subtree structure.
     *
     * We visit every possible node in the main tree as a
     * potential root of subRoot.
     *
     * For each candidate node, isSame() verifies both
     * structure and node values.
     *
     * If any candidate matches completely, subRoot is
     * present in root.
     *
     * Example:
     *
     * root subRoot
     *
     * 3 4
     * / \ / \
     * 4 5 1 2
     * / \
     * 1 2
     *
     * isSame(3, 4) -> false
     * isSame(4, 4) -> true
     *
     * Answer: true
     *
     * Pattern Insight:
     * Separate subtree searching from tree comparison.
     *
     * Key idea:
     * - DFS searches every possible matching root.
     * - Recursive comparison verifies identical structure.
     * - Both node values and child structures must match.
     * - A null node must match only another null node.
     * - Short-circuit OR stops searching once a match is found.
     *
     * Mistake I Made:
     * - None recorded.
     *
     * Time Complexity: O(m * n)
     * For each of the n nodes in root, isSame() can
     * compare up to m nodes in subRoot.
     *
     * Space Complexity: O(h + k)
     * h = height of root recursion.
     * k = height of subRoot comparison recursion.
     * Worst case O(n + m).
     */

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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (root == null)
            return false;

        // Check whether the current subtree matches subRoot.
        if (isSame(root, subRoot))
            return true;

        // Search in the left and right subtrees.
        return isSubtree(root.left, subRoot) ||
                isSubtree(root.right, subRoot);
    }

    private boolean isSame(TreeNode a, TreeNode b) {

        // Both nodes must be null or both must exist.
        if (a == null || b == null)
            return a == b;

        // Compare values and recursively compare children.
        return a.val == b.val &&
                isSame(a.left, b.left) &&
                isSame(a.right, b.right);
    }

    // ---------- Helpers for main ----------

    public static void main(String[] args) {

        /*
         * root subRoot
         *
         * 3 4
         * / \ / \
         * 4 5 1 2
         * / \
         * 1 2
         */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(4);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(2);

        TreeNode subRoot = new TreeNode(4);

        subRoot.left = new TreeNode(1);
        subRoot.right = new TreeNode(2);

        SubtreeOfAnotherTree solution = new SubtreeOfAnotherTree();

        boolean result = solution.isSubtree(root, subRoot);

        // Expected: true
        System.out.println("Is Subtree: " + result);
    }
}